package com.example.demo;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.model.UserRole;


@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // This will run automatically when the application starts
   @Bean
CommandLineRunner run(UserRepository userRepository) {
    return args -> {

        String mobile = "9876543210";

        if (userRepository.findByMobile(mobile).isEmpty()) {

            User user = User.builder()
                    .name("Venkatesh")
                    .mobile(mobile)
                    .password("password123")
                    .role(UserRole.ADMIN)
                    .build();

            userRepository.save(user);
            System.out.println("Sample user inserted successfully!");

        } else {
            System.out.println("User already exists. Skipping insert.");
        }
    };
}
}