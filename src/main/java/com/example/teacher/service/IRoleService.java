package com.example.teacher.service;

import com.example.teacher.model.Role;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

public interface IRoleService {
    Page<Role> findAll(int page, int size, String orderBy, String direction);

    Role create(Role role);
    List<Role> createAll(List<Role> roles);

    Optional<Role> findById(Integer id);
}
