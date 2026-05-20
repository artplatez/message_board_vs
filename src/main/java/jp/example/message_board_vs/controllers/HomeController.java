package jp.example.message_board_vs.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Home OK";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Controller!";
    }
}
