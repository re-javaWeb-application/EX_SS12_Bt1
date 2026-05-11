package com.re.generalhospitalapp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
public class ReSession12Homework01Application {

    public static void main(String[] args) {
        SpringApplication.run(ReSession12Homework01Application.class, args);
    }

    @Bean
    CommandLineRunner init(){
        return args -> log.info("Hospital Web Service is ready on Embedded Tomcat!");
    }
}
