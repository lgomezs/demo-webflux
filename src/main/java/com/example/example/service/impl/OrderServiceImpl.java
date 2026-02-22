package com.example.example.service.impl;

import com.example.example.dto.OrderRecord;
import com.example.example.dto.ProductDTO;
import com.example.example.repository.OrderRepository;
import com.example.example.service.OrderService;
import com.example.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;

	private final ProductService productService;

	@Override
	public Flux<OrderRecord> findByCustomerId(Long customerId) {
		return this.orderRepository.findByCustomerId(customerId).timeout(Duration.ofSeconds(3)).retry(3)
				.doOnError(e -> log.error("Error fetching orders for customerId: " + customerId, e))
				.map(entity -> new OrderRecord(entity.getId(), entity.getCustomerId(), entity.getOrderNumber(),
						entity.getStatus(), null));
	}

	@Override
	public Mono<OrderRecord> findByCustomerIdAndOrderNumber(Long customerId, String orderNumber) {
		return this.orderRepository.findByCustomerIdAndOrderNumber(customerId, orderNumber)
				.zipWhen(order -> this.productService.findAll().collectList()).map(tupla -> {
					final var order = tupla.getT1();
					final var products = tupla.getT2();

					final var descriptionProduct = products.stream()
							.filter(p -> p.getId().equals(String.valueOf(order.getId()))).findFirst()
							.map(ProductDTO::getDescription).orElse("Unknown Product");

					return new OrderRecord(order.getId(), order.getCustomerId(), order.getOrderNumber(),
							order.getStatus(), descriptionProduct);
				});
	}
}
