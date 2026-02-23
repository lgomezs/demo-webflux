package com.example.example.service;

import com.example.example.domain.Customer;
import com.example.example.domain.Order;
import com.example.example.dto.CustomerRecord;
import com.example.example.dto.OrderRecord;
import com.example.example.repository.CustomerRepository;
import com.example.example.repository.OrderRepository;
import com.example.example.service.impl.CustomerServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {

	@Mock
	CustomerRepository customerRepository;

	@Mock
	OrderRepository orderRepository;

	@InjectMocks
	CustomerServiceImpl customerService;

	@Test
	void findAllTest() {
		final Customer customer = new Customer();
		customer.setEmail("luis@hotmail.com");
		customer.setId(1L);
		customer.setLastName("gomez");

		final Customer customer2 = new Customer();
		customer2.setEmail("miguel@hotmail.com");
		customer2.setId(2L);
		customer2.setLastName("saavedra");

		final Flux<Customer> fluxCustom = Flux.just(customer, customer2);

		Mockito.when(this.customerRepository.findAll()).thenReturn(fluxCustom);

		final CustomerRecord customerRecord = CustomerRecord.builder().id(customer.getId()).email(customer.getEmail())
				.firstName(customer.getFirstName()).lastName(customer.getLastName()).build();

		final CustomerRecord customer2Record = CustomerRecord.builder().id(customer2.getId())
				.email(customer2.getEmail()).firstName(customer2.getFirstName()).lastName(customer2.getLastName())
				.build();

		StepVerifier.create(this.customerService.findAll()).expectNext(customerRecord).expectNext(customer2Record)
				.verifyComplete();
	}

	@Test
	void findAllWithRetryTest() {
		final Customer customer = new Customer();
		customer.setEmail("luis@hotmail.com");
		customer.setId(1L);
		customer.setLastName("gomez");

		final Customer customer2 = new Customer();
		customer2.setEmail("miguel@hotmail.com");
		customer2.setId(2L);
		customer2.setLastName("saavedra");

		final Flux<Customer> fluxCustom = Flux.just(customer, customer2);

		Mockito.when(this.customerRepository.findAll()).thenReturn(Flux.error(new RuntimeException("Error")),
				Flux.error(new RuntimeException("Error db")), fluxCustom);

		final CustomerRecord customerRecord = CustomerRecord.builder().id(customer.getId()).email(customer.getEmail())
				.firstName(customer.getFirstName()).lastName(customer.getLastName()).build();

		final CustomerRecord customer2Record = CustomerRecord.builder().id(customer2.getId())
				.email(customer2.getEmail()).firstName(customer2.getFirstName()).lastName(customer2.getLastName())
				.build();

		StepVerifier.create(this.customerService.findAll()).expectNext(customerRecord).expectNext(customer2Record)
				.verifyComplete();

		Mockito.verify(this.customerRepository, Mockito.times(3)).findAll();
	}

	@Test
	void findAllTestError() {

		Mockito.when(this.customerRepository.findAll())
				.thenReturn(Flux.error(new RuntimeException("Error fetching all customers")));

		StepVerifier.create(this.customerService.findAll()).expectError(RuntimeException.class).verify();

	}

	@Test
	void findByIdTest() {
		final Customer customer = new Customer();
		customer.setEmail("luis@hotmail.com");
		customer.setId(1L);
		customer.setLastName("gomez");

		final Mono<Customer> fluxCustom = Mono.just(customer);

		final Order order = new Order();
		order.setId(1L);
		order.setCustomerId(1L);
		order.setOrderNumber("1234");
		order.setStatus("PENDING");

		final List<OrderRecord> orders = List
				.of(OrderRecord.builder().id(order.getId()).customerId(order.getCustomerId())
						.orderNumber(order.getOrderNumber()).status(order.getStatus()).build());

		Mockito.when(this.customerRepository.findById(1L)).thenReturn(fluxCustom);

		Mockito.when(this.orderRepository.findByCustomerId(1L)).thenReturn(Flux.just(order));

		final CustomerRecord customerRecord = CustomerRecord.builder().id(customer.getId()).email(customer.getEmail())
				.firstName(customer.getFirstName()).lastName(customer.getLastName()).orders(orders).build();

		StepVerifier.create(this.customerService.findById(1L)).expectNext(customerRecord).verifyComplete();

		Mockito.verify(this.customerRepository, Mockito.times(1)).findById(1L);
	}

}
