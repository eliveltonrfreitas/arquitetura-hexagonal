package com.pattern.hexagonal.application;

import org.springframework.stereotype.Service;

import com.pattern.hexagonal.domain.HelloMessage;
import com.pattern.hexagonal.port.in.HelloUseCase;

@Service
public class HelloService implements HelloUseCase {

    @Override
    public HelloMessage sayHello(String name) {
        if (name == null || name.trim().isEmpty()) {
            name = "World";
        }
        return new HelloMessage("Hello, " + name + "!");
    }
}

