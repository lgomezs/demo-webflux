package com.example.example.service;

import com.example.example.dto.OrderRecord;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderService {

	Flux<OrderRecord> findByCustomerId(Long customerId);

	Mono<OrderRecord> findByCustomerIdAndOrderNumber(Long customerId, String orderNumber);
}
