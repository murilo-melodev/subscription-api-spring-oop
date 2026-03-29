package com.murilo.subscription_api.service;

import com.murilo.subscription_api.model.User;
import com.murilo.subscription_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService (UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {
        if (user.getAge() == null || user.getAge() < 18) {
            throw new IllegalArgumentException("You must be over 18");

        }
        return userRepository.save(user);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }

    public void deleteById(String id) {
        userRepository.deleteById(id);
    }



}
