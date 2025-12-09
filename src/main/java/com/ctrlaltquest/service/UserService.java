package com.ctrlaltquest.service;

import com.ctrlaltquest.dto.UserDTO;
import com.ctrlaltquest.entity.User;
import com.ctrlaltquest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return userRepository.save(user);
    }

    public Optional<User> login(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPasswordHash())) {
            return user;
        }
        return Optional.empty();
    }

    public void updateXp(Long userId, int xp) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setCurrentXp(user.getCurrentXp() + xp);
        // Lógica de level up si excede threshold
        userRepository.save(user);
    }

    public UserDTO getUserProfile(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        // Mapear más
        return dto;
    }
}