package com.dobrev.webflux_playground.sec08;

import com.dobrev.webflux_playground.sec08.dto.ProductDto;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.nio.file.Path;
import java.time.Duration;

@Slf4j
public class ProductsUploadDownloadTest {

    private final ProductClient productClient = new ProductClient();

    @Test
    void upload() {
        var flux = Flux.range(1, 10)
                .map(i -> new ProductDto(null, "iphone" + i, i))
                .delayElements(Duration.ofSeconds(2));

        productClient.uploadProducts(flux)
                .doOnNext(product -> log.info("product uploaded: {}", product))
                .then()
                .as(StepVerifier::create)
                .expectComplete()
                .verify();
    }

    @Test
    void download() {
        productClient.downloadProducts()
                .map(ProductDto::toString)
                .as(flux -> FileWriter.create(flux, Path.of("products.txt")))
                .as(StepVerifier::create)
                .expectComplete()
                .verify();
    }
}
