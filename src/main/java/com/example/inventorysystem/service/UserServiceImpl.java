package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.exception.UserNotFoundException;
import com.example.inventorysystem.model.User;
import com.example.inventorysystem.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    public User saveUser(User user) {
        return userRepo.save(user);
    }

    public User getUser(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public List<User> listUsers() {
        return userRepo.findAll();
    }

    public User updateUser(Long id, User user) {

        User existing = getUser(id);

        if (user.getUsername() != null) {
            existing.setUsername(user.getUsername());
        }
        if (user.getPassword() != null) {
            existing.setPassword(user.getPassword());
        }
        if (user.getRole() != null) {
            existing.setRole(user.getRole());
        }

        return userRepo.save(existing);
    }

    public void deleteUser(Long id) {
        User user = getUser(id);
        userRepo.delete(user);
    }
}
