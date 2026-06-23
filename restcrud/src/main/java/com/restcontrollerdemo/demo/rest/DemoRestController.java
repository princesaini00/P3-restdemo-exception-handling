package com.restcontrollerdemo.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class DemoRestController {

    // Code for /hello endpoint
    @GetMapping("/hello") 
    public String sayHello() {
        return "Hello world!! Prince Here!!!! i hope you know me, do you? Yup i know you for sure.";
    }
}
