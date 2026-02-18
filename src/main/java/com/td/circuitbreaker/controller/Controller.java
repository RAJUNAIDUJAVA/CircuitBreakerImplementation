package com.td.circuitbreaker.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Controller {
    @Autowired
    RestTemplate restTemplate;

    @CircuitBreaker(name = "firstbreaker",fallbackMethod = "m1")
    @GetMapping("getDetails/{id}")
    public String getDetails(@PathVariable int id){
        ResponseEntity <Employee> result=restTemplate.getForEntity("http://localhost:8081/get/"+id, Employee.class);
        Employee employee = result.getBody();
        return employee.getName();
    }

    public String m1(int id,Throwable throwable){
        return "circuit tripped";
    }
}
