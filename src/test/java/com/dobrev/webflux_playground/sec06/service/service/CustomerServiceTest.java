package com.dobrev.webflux_playground.sec06.service.service;

import com.dobrev.webflux_playground.sec05.dto.CustomerDto;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "sec=sec06")
@AutoConfigureWebTestClient
@Slf4j
class CustomerServiceTest {

    @Autowired
    private WebTestClient client ;

    @Test
    void unauthorised(){
        this.client.get()
                .uri("/customers")
                .exchange()
                .expectStatus().isUnauthorized();

        this.validateGet("secret", HttpStatus.UNAUTHORIZED);
    }

    @Test
    void standardCategory(){
        this.validateGet("secret123", HttpStatus.OK);
        this.validatePost("secret123", HttpStatus.FORBIDDEN);
    }

    @Test
    void primeCategory(){
        this.validateGet("secret456", HttpStatus.OK);
        this.validatePost("secret456", HttpStatus.OK);
    }

    private void validateGet(String token, HttpStatus expectedStatus) {
        this.client.get()
                .uri("/customers")
                .header("auth-token", token)
                .exchange()
                .expectStatus().isEqualTo(expectedStatus);
    }

    private void validatePost(String token, HttpStatus expectedStatus) {
        var dto = new CustomerDto(null, "dima", "dina@gmail.com");
        this.client.post()
                .uri("/customers")
                .bodyValue(dto)
                .header("auth-token", token)
                .exchange()
                .expectStatus().isEqualTo(expectedStatus);
    }
}