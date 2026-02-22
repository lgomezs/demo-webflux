package com.example.example.controller;

import com.example.example.dto.CustomerRecord;
import com.example.example.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/customers")
@Slf4j
@RequiredArgsConstructor
public class CustomerController {

	private final CustomerService customerService;

	@GetMapping
	public Flux<CustomerRecord> getCustomers() {
		return this.customerService.findAll();
	}

	@GetMapping("/{id}")
	public Mono<CustomerRecord> getCustomerById(@PathVariable final Long id) {
		return this.customerService.findById(id);
	}
}
