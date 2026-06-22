package com.farmacia.receitas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReceitasApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReceitasApplication.class, args);
    }
}
