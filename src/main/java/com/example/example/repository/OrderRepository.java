package com.example.example.repository;

import com.example.example.domain.Order;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderRepository extends ReactiveCrudRepository<Order, Long> {

	Flux<Order> findByCustomerId(Long customerId);

	@Query("SELECT id , customer_id, order_number , status  FROM sales.order_customer  WHERE customer_id = :customerId AND order_number = :orderNumber")
	Mono<Order> findByCustomerIdAndOrderNumber(Long customerId, String orderNumber);
}
