package com.example.bookmydoctor.service;

import org.springframework.stereotype.Service;
import com.example.bookmydoctor.model.User;
import com.example.bookmydoctor.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
