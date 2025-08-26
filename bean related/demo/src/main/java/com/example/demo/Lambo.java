package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Lambo implements Car {

    @Override
    public void horn() {
        System.out.println("lambo horns");
    }

}
