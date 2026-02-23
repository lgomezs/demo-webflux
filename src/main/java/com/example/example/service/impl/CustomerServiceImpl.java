package com.example.example.service.impl;

import com.example.example.domain.Customer;
import com.example.example.dto.CustomerRecord;
import com.example.example.dto.OrderRecord;
import com.example.example.repository.CustomerRepository;
import com.example.example.repository.OrderRepository;
import com.example.example.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.sql.SQLTimeoutException;
import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;

	private final OrderRepository orderRepository;

	@Override
	public Flux<CustomerRecord> findAll() {
		return Flux.defer(() -> this.customerRepository.findAll())
				.doOnError(e -> log.error("Error fetching customers", e)).retry(2)
				.onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch customers after retries", e)))
				.map(e -> CustomerRecord.builder().id(e.getId()).firstName(e.getFirstName()).lastName(e.getLastName())
						.email(e.getEmail()).build());
	}

	@Override
	public Mono<CustomerRecord> findById(Long id) {
		return this.customerRepository.findById(id).retry(2)
				.switchIfEmpty(Mono
						.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found with id: " + id)))
				.zipWhen(e -> this.orderRepository.findByCustomerId(e.getId()).collectList()).map(tuple -> {
					final var customer = tuple.getT1();
					final var orders = tuple.getT2();

					final var orderRecords = orders.stream().map(order -> {
						return OrderRecord.builder().id(order.getId()).customerId(order.getCustomerId())
								.orderNumber(order.getOrderNumber()).status(order.getStatus()).build();
					}).toList();

					return CustomerRecord.builder().id(customer.getId()).firstName(customer.getFirstName())
							.lastName(customer.getLastName()).email(customer.getEmail()).orders(orderRecords).build();
				}).doOnError(e -> log.error("Error fetching customer with id: " + id, e))
				.onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch customer after retries", e)));
	}

	@Override
	public Mono<CustomerRecord> save(CustomerRecord customer) {
		final Customer customerEntity = new Customer();
		customerEntity.setEmail(customer.email());
		customerEntity.setFirstName(customer.firstName());
		customerEntity.setLastName(customer.lastName());

		return this.customerRepository.save(customerEntity)
				.retryWhen(
						Retry.backoff(2, Duration.ofSeconds(1)).filter(error -> error instanceof SQLTimeoutException))
				.map(e -> CustomerRecord.builder().id(e.getId()).firstName(e.getFirstName()).lastName(e.getLastName())
						.email(e.getEmail()).build());
	}

	@Override
	public Mono<Void> deleteById(Long id) {
		return this.customerRepository.deleteById(id)
				.doOnError(e -> log.error("Error deleting customer with id: " + id, e)).retry(2)
				.onErrorResume(e -> Mono.error(new RuntimeException("Failed to delete customer after retries", e)));
	}
}
