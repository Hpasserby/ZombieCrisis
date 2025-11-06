package com.zombiecrisis.service;

import com.zombiecrisis.entity.User;
import java.util.Optional;

public interface UserService {
    User register(User user);
    User activateAccount(String activationCode);
    String login(String username, String password);
    String refreshToken(String refreshToken);
    User getUserByUsername(String username);
    User getUserByEmail(String email);
    User updateUser(User user);
    void deleteUser(Long userId);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
