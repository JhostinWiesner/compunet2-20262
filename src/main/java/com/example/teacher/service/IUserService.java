package com.example.teacher.service;

import com.example.teacher.model.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

public interface IUserService {
    User create(User user, Integer roleId);
    Page<User> findAll(int page, int size, String orderBy, String direction);
    Optional<User> findById(Integer id);
    List<User> findAll();
}
