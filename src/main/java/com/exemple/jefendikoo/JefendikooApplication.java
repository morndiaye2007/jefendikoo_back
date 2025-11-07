package com.exemple.jefendikoo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.exemple.jefendikoo")
public class JefendikooApplication {

    public static void main(String[] args) {
        SpringApplication.run(JefendikooApplication.class, args);
    }

}