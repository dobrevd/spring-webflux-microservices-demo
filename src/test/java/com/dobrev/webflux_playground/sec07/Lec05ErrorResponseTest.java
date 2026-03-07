package com.dobrev.webflux_playground.sec07;

import com.dobrev.webflux_playground.sec07.dto.CalculatorResponse;
import com.dobrev.webflux_playground.sec07.dto.Product;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.http.ProblemDetail;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.test.StepVerifier;

@Slf4j
public class Lec05ErrorResponseTest extends AbstractWebClient {

    private final WebClient client = createWebClient();

    @Test
    void handlingError() {
//        client.get()
//                .uri("/lec05/calculator/{a}/{b}", 10, 20)
//                .headers(headers -> headers.set("operation", "+"))
//                .onErrorReturn(new CalculatorResponse(0, 0, null, 0.0))
//                .doOnError(WebClientResponseException.class, ex -> log.info("{}", ex.getResponseBodyAs(ProblemDetail.class)))
//                .onErrorReturn(WebClientResponseException.InternalServerError.class, new CalculatorResponse(0, 0, null, 0.0))
//                .onErrorReturn(WebClientResponseException.BadRequest.class, new CalculatorResponse(0, 0, null, -1.0))
//                .retrieve()
//                .bodyToMono(Product.class)
//                .doOnNext(print())
//                .then()
//                .as(StepVerifier::create)
//                .expectComplete()
//                .verify();
    }
}
