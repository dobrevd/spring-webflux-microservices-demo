package com.dobrev.webflux_playground.sec06.config;

import com.dobrev.webflux_playground.sec06.exceptions.CustomerNotFoundException;
import com.dobrev.webflux_playground.sec06.exceptions.InvalidInputException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;

@Service
public class ApplicationExceptionHandler {

    public Mono<ServerResponse> handleException(CustomerNotFoundException ex, ServerRequest request) {
        var status = HttpStatus.NOT_FOUND;
        var problem = ProblemDetail.forStatusAndDetail(status, ex.getMessage());
        problem.setType(URI.create("http://example.com/problems/customer-not-found"));
        problem.setTitle("Customer Not Found");
        problem.setInstance(URI.create(request.path()));
        return ServerResponse.status(status).bodyValue(problem);
    }

    public Mono<ServerResponse> handleException(InvalidInputException ex, ServerRequest request) {
        var status = HttpStatus.BAD_REQUEST;
        var problem = ProblemDetail.forStatusAndDetail(status, ex.getMessage());
        problem.setType(URI.create("http://example.com/problems/invalid-input"));
        problem.setTitle("Invalid Input");
        problem.setInstance(URI.create(request.path()));
        return ServerResponse.status(status).bodyValue(problem);
    }
}
