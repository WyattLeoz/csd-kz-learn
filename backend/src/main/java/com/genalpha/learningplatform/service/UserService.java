package com.genalpha.learningplatform.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}




