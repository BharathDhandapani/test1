package com.example.testGateway.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    public String getHelloWorld() {
        return "hello Dello";
    }

    @GetMapping("/getName")
    public String getNameWorld() {
        return "Bharath";
    }
}
