package com.dobrev.webflux_playground.sec02.repository;

import com.dobrev.webflux_playground.sec02.entity.Customer;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import reactor.test.StepVerifier;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public class CustomerRepositoryTest extends AbstractTest {
    @Autowired
    CustomerOrderRepository customerOrderRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void findAll() {
        customerRepository.findAll()
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .expectNextCount(10)
                .expectComplete()
                .verify();
    }

    @Test
    void findById() {
        customerRepository.findById(2)
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .assertNext(c -> assertThat(c.getName()).isEqualTo("mike"))
                .expectComplete()
                .verify();
    }

    @Test
    void insertCustomer() {
        var customer = new Customer();
        customer.setName("mike");
        customer.setEmail("mike@gmail.com");

        customerRepository.save(customer)
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .assertNext(c -> assertThat(c.getId()).isNotNull())
                .expectComplete()
                .verify();
    }

    @Test
    void updateCustomer() {
        customerRepository.findByName("ethan")
                .doOnNext(c -> c.setName("tom"))
                .flatMap(c -> customerRepository.save(c))
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .assertNext(c -> assertThat(c.getName()).isEqualTo("tom"))
                .expectComplete()
                .verify();
    }

    @Test
    void findByPriceRange() {
        productRepository.findByPriceBetween(1000, 3000)
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .expectNextCount(4)
                .expectComplete()
                .verify();
    }

    @Test
    void pageable() {
        productRepository.findBy(PageRequest.of(0, 3)
                        .withSort(Sort.by("price").ascending()))
                .doOnNext(c -> log.info("customer:{}", c))
                .as(StepVerifier::create)
                .assertNext(c -> assertThat(c.price()).isEqualTo(200))
                .assertNext(c -> assertThat(c.price()).isEqualTo(250))
                .assertNext(c -> assertThat(c.price()).isEqualTo(300))
                .expectComplete()
                .verify();
    }

    @Test
    void findByCustomerName() {
        customerOrderRepository.findByCustomerName("mike")
                .doOnNext(c -> log.info("customer order:{}", c))
                .as(StepVerifier::create)
                .expectNextCount(2)
                .expectComplete()
                .verify();
    }


}
