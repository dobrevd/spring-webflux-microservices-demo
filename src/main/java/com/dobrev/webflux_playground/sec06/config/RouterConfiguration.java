package com.dobrev.webflux_playground.sec06.config;

import com.dobrev.webflux_playground.sec06.exceptions.CustomerNotFoundException;
import com.dobrev.webflux_playground.sec06.exceptions.InvalidInputException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouterConfiguration {
    @Autowired
    private CustomerRequestHandler customerRequestHandler;
    @Autowired
    private ApplicationExceptionHandler applicationExceptionHandler;

    @Bean
    public RouterFunction<ServerResponse> customerRoutes() {
        return RouterFunctions.route()
                .GET("/customers", customerRequestHandler::allCustomers)
                .GET("customers/paginated",  customerRequestHandler::paginatedCustomers)
                .GET("/customers/{id}", customerRequestHandler::getCustomer)
                .POST("/customers", customerRequestHandler::saveCustomer)
                .PUT("/customers/{id}", customerRequestHandler::updateCustomer)
                .DELETE("/customers/{id}", customerRequestHandler::deleteCustomer)
                .onError(CustomerNotFoundException.class, applicationExceptionHandler::handleException)
                .onError(InvalidInputException.class, applicationExceptionHandler::handleException)
                .build();
    }
}
