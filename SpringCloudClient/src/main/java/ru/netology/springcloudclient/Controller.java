package ru.netology.springcloudclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@EnableAutoConfiguration
@RestController
public class Controller {

    @Value("${greeting.message}")
    private String message;

    @GetMapping("/")
    public String getMessage() {
        return message;
    }

}
