package com.example.example.controller;

import com.example.example.dto.OrderRecord;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/order")
@Slf4j
@RequiredArgsConstructor
public class OrderController {

	private final com.example.example.service.OrderService orderService;

	@GetMapping("/{customerId}/{orderNumber}")
	public Mono<OrderRecord> getOrderCustomerNYCustomerIdAndOrderNumber(@PathVariable Long customerId,
			@PathVariable String orderNumber) {
		return this.orderService.findByCustomerIdAndOrderNumber(customerId, orderNumber);
	}
}
