package com.example.example.controller;

import com.example.example.dto.CustomerRecord;
import com.example.example.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@WebFluxTest(controllers = CustomerController.class)
public class CustomerControllerTest {

	@Autowired
	private WebTestClient webTestClient;

	@MockitoBean
	CustomerService customerService;

	@Test
	public void testFindAll() {

		final CustomerRecord customerRecord = CustomerRecord.builder().id(1L).email("lui@hotail.com").firstName("luis")
				.lastName("gomez").build();

		Mockito.when(this.customerService.findAll()).thenReturn(Flux.just(customerRecord));

		this.webTestClient.get().uri("/customers").exchange().expectStatus().isOk().expectBodyList(CustomerRecord.class)
				.hasSize(1).contains(customerRecord);
	}

	@Test
	public void savetTest() {

		final CustomerRecord customerRecord = CustomerRecord.builder().id(1L).email("lui@hotail.com").firstName("luis")
				.lastName("gomez").build();

		Mockito.when(this.customerService.save(customerRecord)).thenReturn(Mono.just(customerRecord));

		this.webTestClient.post().uri("/customers").bodyValue(customerRecord).exchange().expectStatus().isOk()
				.expectBody(CustomerRecord.class);
	}

}
