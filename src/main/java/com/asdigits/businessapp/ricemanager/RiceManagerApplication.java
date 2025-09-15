package com.asdigits.businessapp.ricemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class RiceManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RiceManagerApplication.class, args);
    }

}
