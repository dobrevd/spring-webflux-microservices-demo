package com.dobrev.webflux_playground.sec09.service;

import com.dobrev.webflux_playground.sec09.dto.ProductDto;
import com.dobrev.webflux_playground.sec09.mapper.EntityDtoMapper;
import com.dobrev.webflux_playground.sec09.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository repository;
    private Sinks.Many<ProductDto> sink;

    public Mono<ProductDto> saveProducts(Mono<ProductDto> mono) {
        return mono.map(EntityDtoMapper::toEntity)
                .flatMap(repository::save)
                .map(EntityDtoMapper::toDto)
                .doOnNext(sink::tryEmitNext);
    }

    public Flux<ProductDto> productStream() {
        return sink.asFlux();
    }
}
