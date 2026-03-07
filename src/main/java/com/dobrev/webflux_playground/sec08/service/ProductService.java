package com.dobrev.webflux_playground.sec08.service;

import com.dobrev.webflux_playground.sec08.dto.ProductDto;
import com.dobrev.webflux_playground.sec08.mapper.EntityDtoMapper;
import com.dobrev.webflux_playground.sec08.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public Flux<ProductDto> saveProducts(Flux<ProductDto> flux) {
        return flux.map(EntityDtoMapper::toEntity)
                .as(repository::saveAll)
                .map(EntityDtoMapper::toDto);
    }


    public Mono<Long> getProductsCount() {
        return repository.count();
    }

    public Flux<ProductDto> allProducts() {
        return repository.findAll()
                .map(EntityDtoMapper::toDto);
    }
}
