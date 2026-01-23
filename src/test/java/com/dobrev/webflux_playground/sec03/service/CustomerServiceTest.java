package com.dobrev.webflux_playground.sec03.service;

import com.dobrev.webflux_playground.sec03.entity.Customer;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "sec=sec03")
@AutoConfigureWebTestClient
@Slf4j
class CustomerServiceTest {

    @Autowired
    private WebTestClient client;

    @Test
    void getAllCustomers() {
        client.get()
                .uri("/customers")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBodyList(Customer.class)
                .value(list -> log.info("{}", list))
                .hasSize(10);
    }

    @Test
    void testGetAllCustomers() {
        client.get()
                .uri("/customers/paginated?page=3&size=2")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .consumeWith(r -> log.info("{}", r.getResponseBody()))
                .jsonPath("$.length()").isEqualTo(2)
                .jsonPath("$[0].id").isEqualTo(5)
                .jsonPath("$[1].id").isEqualTo(6);
    }
}