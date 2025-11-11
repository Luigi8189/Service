package com.example.Service.service;

import com.example.Service.component.MyComponent;
import org.springframework.stereotype.Service;


@Service
public class MyService {


    private final MyComponent myComponent;

    public MyService(MyComponent myComponent) {
        this.myComponent = myComponent;
        System.out.println("MyService constructor has been called");

    }

    public String getName() {
        System.out.println("MyService.getname() has been called");
        return myComponent.getMyComponentName();
    }
}