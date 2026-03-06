package com.zona_tech.crypto_backend.service;

import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User acceptTerms(String uid) {
        User user = getUserOrThrow(uid);
        user.setTermsAcceptedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public User updateFcmToken(String uid, String fcmToken) {
        User user = getUserOrThrow(uid);
        user.setFcmToken(fcmToken);
        return userRepository.save(user);
    }

    // Helper privado
    private User getUserOrThrow(String uid) {
        return userRepository.findById(uid)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + uid));
    }
}