package com.itbulls.learnit.authlab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point. Tests use MockMvc, so you don't need to run the server
 * to complete the lab, but you can run this class if you want to.
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
