package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataInitializer(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.roleRepo = roleRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        Role adminRole = roleRepo.findByName("ADMIN").orElseGet(() ->
                roleRepo.save(new Role("ADMIN")));

        Role counsellorRole = roleRepo.findByName("COUNSELLOR").orElseGet(() ->
                roleRepo.save(new Role("COUNSELLOR")));

        if (userRepo.findByEmail("admin@gmail.com").isEmpty()) {
            User admin = new User();
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.getRoles().add(adminRole);
            userRepo.save(admin);
        }

        if (userRepo.findByEmail("counsellor@gmail.com").isEmpty()) {
            User counsellor = new User();
            counsellor.setEmail("counsellor@gmail.com");
            counsellor.setPassword(passwordEncoder.encode("counsellor123"));
            counsellor.getRoles().add(counsellorRole);
            userRepo.save(counsellor);
        }
    }
}
