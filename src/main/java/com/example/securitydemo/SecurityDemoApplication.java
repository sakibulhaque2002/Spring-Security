package com.example.securitydemo;

import com.example.securitydemo.model.AppUser;
import com.example.securitydemo.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SecurityDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecurityDemoApplication.class, args);
    }

    // Insert users on startup
    @Bean
    public CommandLineRunner loadUsers(AppUserRepository repo, PasswordEncoder encoder) {
        return args -> {
            repo.save(new AppUser("sakib", encoder.encode("pass"), "ADMIN"));
            repo.save(new AppUser("akib", encoder.encode("pass"), "MANAGER"));
            repo.save(new AppUser("rakib", encoder.encode("pass"), "USER_ADVANCED"));
            repo.save(new AppUser("nagib", encoder.encode("pass"), "USER_BASIC"));
        };
    }
}
