package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.User;

public interface UserService {

    List<User> findAll();
    User findById(Long id);
    User create(User user);
    User update(Long id, User user);
    void delete(Long id);
}
