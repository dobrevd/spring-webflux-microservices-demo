package com.dobrev.webflux_playground.sec06.mapper;

import com.dobrev.webflux_playground.sec06.dto.CustomerDto;
import com.dobrev.webflux_playground.sec06.entity.Customer;

import javax.validation.constraints.NotNull;


public class EntityDtoMapper {

    public static Customer toEntity(CustomerDto dto) {
        var customer = new Customer();
        customer.setName(dto.name());
        customer.setEmail(dto.email());
        customer.setId(dto.id());
        return customer;
    }
    @NotNull
    public static CustomerDto toDto(Customer customer) {
        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getEmail()
        );
    }
}
