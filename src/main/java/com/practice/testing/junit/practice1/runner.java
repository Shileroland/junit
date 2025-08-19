package com.practice.testing.junit.practice1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class runner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hello, this is a command line runner in Spring Boot!");
    }
}
