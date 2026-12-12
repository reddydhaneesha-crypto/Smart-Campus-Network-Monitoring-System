package com.codewith.firstApp.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {
    @GetMapping("/order")
    public String getOrder(@RequestParam(value = "id", defaultValue = "0") String id) {
        return "Order ID: " + id + " - Details not implemented yet.";
    }
    
}
