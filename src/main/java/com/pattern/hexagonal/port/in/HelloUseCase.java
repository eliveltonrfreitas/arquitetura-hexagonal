package com.pattern.hexagonal.port.in;

import com.pattern.hexagonal.domain.HelloMessage;

public interface HelloUseCase {
    HelloMessage sayHello(String name);
}

