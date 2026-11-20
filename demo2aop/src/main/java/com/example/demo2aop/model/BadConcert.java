package com.example.demo2aop.model;

import org.springframework.stereotype.Component;

@Component
public class BadConcert implements Performance {

    @Override
    public void perform() {
        System.out.println("lelelelele");
        throw new RuntimeException("Arrrrrrrgh!!!!");
    }
}
