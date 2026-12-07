package org.example.quartzjob_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QuartzjobSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuartzjobSpringApplication.class, args);
        System.out.println("QuartzjobSpringApplication started");
    }

}
