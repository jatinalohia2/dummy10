package com.techTamashaWithJatin.SpringbootTutorial.test;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component // bean created
@Scope("prototype")
public class Car {

    public void startEngine(){
        System.out.println("Engine starts....");
    }

    @PostConstruct
    public void beforeStartEngine(){
        System.out.println("Before engine starts...");
    }

    @PreDestroy
    public void afterStartEngine(){
        System.out.println("Before engine starts...");
    }

}
