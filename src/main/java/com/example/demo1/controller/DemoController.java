package com.example.demo1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/getA")
    public String user() {
        return "Aatrey Warke";
    }

    @GetMapping("/getP")
    public String set() {
        return "Prathameshsingh Rajput";
    }
}
