package com.td.circuitbreaker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Controller {
    @Autowired
    RestTemplate restTemplate;

    @GetMapping("getDetails/{id}")
    public String getDetails(){
        Employee result=restTemplate.getForObject("http://localhost:8081/get/2", Employee.class);
        System.out.println("can able to get the response");
        return result.getName();
    }
}
