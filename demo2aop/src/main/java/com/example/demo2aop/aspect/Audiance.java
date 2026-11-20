package com.example.demo2aop.aspect;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Audiance {


    @Before("execution(*com.example.demo2aop.aspect)")
    void silenceCellPhones(){

        System.out.println("====SIlence cell phones");
    }
}

