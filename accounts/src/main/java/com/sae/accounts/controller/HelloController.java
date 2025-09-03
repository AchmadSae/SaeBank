package com.sae.accounts.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {

    @GetMapping("/say")
    public String say(){
        String message = "Hai ! this is from controllers Hello and code has been changed run in container checked successfully";
        return message;
    }
}
