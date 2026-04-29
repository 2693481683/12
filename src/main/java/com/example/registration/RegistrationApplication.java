package com.example.registration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 报名系统主应用类
 */
@SpringBootApplication
public class RegistrationApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RegistrationApplication.class, args);
        System.out.println("==============================================");
        System.out.println("报名系统已启动成功！");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("H2控制台: http://localhost:8080/h2-console");
        System.out.println("==============================================");
    }
}
