package com.MumbaiIT.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test() {
        return "JWT Working";
    }


    @GetMapping("/api/role/recruiter")
    public String recruiter() {
        return "recruiter";
    }
    @GetMapping("/api/role/admin")
    public String admin() {
        return "admin";
    }
}