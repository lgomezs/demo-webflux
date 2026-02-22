package com.example.example.service;

import com.example.example.dto.CustomerRecord;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerService {

	Flux<CustomerRecord> findAll();

	Mono<CustomerRecord> findById(Long id);

	Mono<CustomerRecord> save(CustomerRecord customer);

	Mono<Void> deleteById(Long id);

}
