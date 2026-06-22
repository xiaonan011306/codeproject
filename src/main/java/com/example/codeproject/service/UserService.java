package com.example.codeproject.service;

import com.example.codeproject.entity.User;
import java.util.List;

public interface UserService {
    List<User> listAll();
    User getById(Long id);
    void save(User user);
    void delete(Long id);
}