package com.example.Service.component;

import org.springframework.stereotype.Component;

@Component
public class MyComponent {

    private final String myComponentName;

    public MyComponent() {
        this.myComponentName = "Luigi";
        System.out.println("MyComponment constructor has been called");

    }

    public String getMyComponentName() {
        System.out.println("MyComponent.getMyComponentName() has been called");
        return myComponentName;
    }
}