package com.winter.burst;

import org.springframework.stereotype.Component;

@Component("espressomachine")
public class EspressoMachine {
    
    public String brew() {
        return "Brew coffee with Espresso Machine";
    }
}