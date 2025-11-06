package com.zombiecrisis.service.impl;

import com.zombiecrisis.entity.User;
import com.zombiecrisis.repository.UserRepository;
import com.zombiecrisis.service.UserService;
import com.zombiecrisis.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public User register(User user) {
        // Check if username or email already exists
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Generate activation code
        user.setActivationCode(UUID.randomUUID().toString());
        user.setActivated(false);

        // Set create and update time
        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);
        user.setLoginCount(0);
        user.setGold(0);
        user.setDiamonds(0);

        return userRepository.save(user);
    }

    @Override
    public User activateAccount(String activationCode) {
        Optional<User> optionalUser = userRepository.findAll().stream()
                .filter(user -> user.getActivationCode().equals(activationCode))
                .findFirst();

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("Invalid activation code");
        }

        User user = optionalUser.get();
        user.setActivated(true);
        user.setActivationCode(null);
        user.setUpdateTime(new Date());

        return userRepository.save(user);
    }

    @Override
    public String login(String username, String password) {
        Optional<User> optionalUser = userRepository.findByUsernameOrEmail(username, username);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("Invalid username or password");
        }

        User user = optionalUser.get();

        // Check if password is correct
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        // Check if account is activated
        if (!user.getActivated()) {
            throw new RuntimeException("Account not activated");
        }

        // Update login information
        user.setLastLoginTime(new Date());
        user.setLoginCount(user.getLoginCount() + 1);
        user.setUpdateTime(new Date());
        userRepository.save(user);

        // Generate JWT token
        return jwtUtil.generateToken(user.getUsername());
    }

    @Override
    public String refreshToken(String refreshToken) {
        // Validate refresh token
        if (!jwtUtil.validateRefreshToken(refreshToken)) {
            throw new RuntimeException("Invalid refresh token");
        }

        // Extract username from refresh token
        String username = jwtUtil.extractUsername(refreshToken);

        // Generate new access token
        return jwtUtil.generateToken(username);
    }

    @Override
    public User getUserByUsername(String username) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        return optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User getUserByEmail(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        return optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User updateUser(User user) {
        Optional<User> optionalUser = userRepository.findById(user.getId());
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found");
        }

        User existingUser = optionalUser.get();
        existingUser.setNickname(user.getNickname());
        existingUser.setAvatarUrl(user.getAvatarUrl());
        existingUser.setGold(user.getGold());
        existingUser.setDiamonds(user.getDiamonds());
        existingUser.setUpdateTime(new Date());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public Boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
