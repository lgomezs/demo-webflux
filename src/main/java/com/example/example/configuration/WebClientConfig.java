package com.example.example.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebClientConfig {

	@Bean
	public org.springframework.web.reactive.function.client.WebClient webClient() {
		return org.springframework.web.reactive.function.client.WebClient.builder()
				.baseUrl("https://699922bf9a9ce1d259f13f92.mockapi.io/api/product")
				.defaultHeaders(httpHeaders -> httpHeaders.setBasicAuth("user", "pass")).build();
	}
}
