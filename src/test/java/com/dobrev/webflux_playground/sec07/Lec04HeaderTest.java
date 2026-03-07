package com.dobrev.webflux_playground.sec07;

import com.dobrev.webflux_playground.sec07.dto.Product;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;

public class Lec04HeaderTest extends AbstractWebClient {

    private final WebClient client = createWebClient( b -> b.defaultHeader("caller-id", "order-service"));

    @Test
    void defaultHeader() {
        var product = new Product(null, "iphone", 1000);
        client.post()
                .uri("/lec04/product/{id}", 1)
                .bodyValue(product)
                .retrieve()
                .bodyToMono(Product.class)
                .doOnNext(print())
                .then()
                .as(StepVerifier::create)
                .expectComplete()
                .verify();
    }

    @Test
    void overrideHeader() {
        var product = new Product(null, "iphone", 1000);
        client.post()
                .uri("/lec04/product/{id}", 1)
                .header("caller-id", "new-value")
                .bodyValue(product)
                .retrieve()
                .bodyToMono(Product.class)
                .doOnNext(print())
                .then()
                .as(StepVerifier::create)
                .expectComplete()
                .verify();
    }
}
