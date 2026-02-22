package com.example.example.service.impl;

import com.example.example.dto.ProductDTO;
import com.example.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final WebClient webClient;

	@Override
	public Flux<ProductDTO> findAll() {
		return this.webClient.get().uri("/product").retrieve().bodyToFlux(ProductDTO.class).retry(3)
				.onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch products after 3 attempts", e)));
	}
}
