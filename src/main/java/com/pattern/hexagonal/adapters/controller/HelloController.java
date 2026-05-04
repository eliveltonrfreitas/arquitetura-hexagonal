package com.pattern.hexagonal.adapters.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pattern.hexagonal.domain.HelloMessage;
import com.pattern.hexagonal.port.in.HelloUseCase;

@RestController
public class HelloController {

    private final HelloUseCase helloUseCase;

    public HelloController(HelloUseCase helloUseCase) {
        this.helloUseCase = helloUseCase;
    }

    @GetMapping("/hello")
    public HelloMessage hello(@RequestParam(value = "name", required = false) String name) {
        return helloUseCase.sayHello(name);
    }
}


