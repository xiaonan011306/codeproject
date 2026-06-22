package com.example.codeproject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.codeproject.mapper")
public class CodeprojectApplication {
    public static void main(String[] args) {
        SpringApplication.run(CodeprojectApplication.class, args);
    }
}