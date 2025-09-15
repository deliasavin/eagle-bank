package com.eaglebank.demo;

import com.eaglebank.demo.users.UserRepository;
import com.eaglebank.demo.users.model.Address;
import com.eaglebank.demo.users.model.UserEntity;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserInitialiser implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserInitialiser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("testuser").isEmpty()) {
            UserEntity testUser = new UserEntity();
            testUser.setName("Test User");
            testUser.setUsername("testuser");
            testUser.setEmail("test@example.com");
            testUser.setPasswordHash(passwordEncoder.encode("someIncrediblySecretThingIsBeingAddedHere232323"));
            testUser.setAddress(new Address("some address", null, null, "some town", "some county", "123456"));
            testUser.setPhoneNumber("1234567890");
            userRepository.save(testUser);
            System.out.println("Test user created.");
        }
    }
}