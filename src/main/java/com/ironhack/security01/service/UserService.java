package com.ironhack.security01.service;

import com.ironhack.security01.model.User;
import com.ironhack.security01.model.UserRole;
import com.ironhack.security01.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection - Spring injects both dependencies automatically
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Register a new user with default USER role.
     * Used by the public /api/auth/register endpoint.
     */
    @Transactional
    public User register(String email, String rawPassword, String username) {
        // Check for duplicate email
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("A user with email " + email + " already exists");
        }

        User user = new User();
        user.setEmail(email);
        // Hash the password before saving - never store raw passwords
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setUsername(username);
        user.setRole(UserRole.USER);

        return userRepository.save(user);
    }

    /**
     * Create a user with a specified role.
     * Used by admin endpoints. Role-aware registration is added in Day 4.
     */
    @Transactional
    public User create(String email, String rawPassword, String fullName, UserRole role) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("A user with email " + email + " already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role != null ? role : UserRole.USER);

        return userRepository.save(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    public boolean checkPassword(User user, String rawPassword) {
        // matches() compares a raw password against the stored BCrypt hash
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }

    public String login(String email, String rawPassword) {
        User user = findByEmail(email);
        if (!checkPassword(user, rawPassword)) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return "login correct! Here's your card to access the building";
    }
}