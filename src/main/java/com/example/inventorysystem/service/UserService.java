package com.example.inventorysystem.service;

import java.util.List;
import com.example.inventorysystem.model.User;

public interface UserService {

    User saveUser(User user);

    User getUser(Long id);

    List<User> listUsers();

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
