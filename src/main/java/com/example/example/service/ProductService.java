package com.example.example.service;

import com.example.example.dto.ProductDTO;
import reactor.core.publisher.Flux;

public interface ProductService {

	Flux<ProductDTO> findAll();
}
