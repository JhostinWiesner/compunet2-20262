package com.example.teacher.service;

import org.springframework.data.domain.Page;

import com.example.teacher.model.Permission;

public interface IPermissionService {
    Page<Permission> findAll(int page, int size, String orderBy, String direction);
}
