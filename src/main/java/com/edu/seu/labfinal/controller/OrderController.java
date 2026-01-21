package com.edu.seu.labfinal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {
    @GetMapping("/")
    public String getUI(){
        return "ui";
    }
}
