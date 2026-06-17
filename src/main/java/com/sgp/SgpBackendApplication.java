package com.sgp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SgpBackendApplication {

    public static void main(String[] args) {
    	System.out.println("MAIL_USERNAME = " + System.getenv("MAIL_USERNAME"));
        System.out.println("ADMIN_EMAIL = " + System.getenv("ADMIN_EMAIL"));
        SpringApplication.run(SgpBackendApplication.class, args);
        
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}