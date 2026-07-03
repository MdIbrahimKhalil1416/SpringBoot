package com.Ibrahim.myApp;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Desktop implements Computer {

    public void compile(){

        System.out.println("Compilling 2 ");
    }
}
