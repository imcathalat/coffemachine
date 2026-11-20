package com.example.demo2aop;

import com.example.demo2aop.model.Performance;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo2aopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Demo2aopApplication.class, args);
        Performance concert = context.getBean("", Performance.class);
        concert.perform();

    }

}
