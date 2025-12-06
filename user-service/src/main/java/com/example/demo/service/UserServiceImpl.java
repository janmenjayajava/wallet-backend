package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<User> findAll() {
        return repo.findAll();
    }

    @Override
    public User findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User create(User user) {
    	 if (repo.existsByEmail(user.getEmail())) {
    	        throw new RuntimeException("Email already exists");
    	    }

    	    user.setCreatedAt(LocalDateTime.now());
    	    return repo.save(user);
    }

    @Override
    public User update(Long id, User user) {
        User existing = findById(id);
        existing.setFullName(user.getFullName());
        existing.setEmail(user.getEmail());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

}
