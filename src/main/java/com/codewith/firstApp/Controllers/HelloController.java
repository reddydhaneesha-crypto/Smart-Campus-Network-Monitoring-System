package com.codewith.firstApp.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping("/")
    @ResponseBody
    public String hello() {
        return "Hello World";
    }

    @PostMapping("/greet")
    @ResponseBody
    public String greet(@RequestBody String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}