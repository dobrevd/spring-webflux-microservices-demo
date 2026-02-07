package com.dobrev.webflux_playground.sec04.exceptions;

public class CustomerNotFoundException extends RuntimeException {

    public static final String MESSAGE = "Customer [id=%d] not found";

    public CustomerNotFoundException(Integer id) {
        super(MESSAGE.formatted(id));
    }
}
