package com.example.taskapp.config;

import com.example.taskapp.model.User;
import com.example.taskapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public DataLoader(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            userRepo.save(new User(
                    "admin",                     // username
                    "admin@example.com",         // email
                    encoder.encode("password"),  // password
                    "ADMIN"                      // role
            ));
            userRepo.save(new User(
                    "user",
                    "user@example.com",
                    encoder.encode("password"),
                    "USER"
            ));
        }
    }
}
