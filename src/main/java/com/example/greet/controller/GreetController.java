package com.example.greet.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class GreetController {
   @GetMapping("/")
    public void home(HttpServletResponse response) throws IOException {
        response.sendRedirect("/greet.html");
    }
}
