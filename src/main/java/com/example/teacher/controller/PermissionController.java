package com.example.teacher.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.teacher.model.Permission;
import com.example.teacher.service.IPermissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final IPermissionService permissionService;

    @GetMapping
    public Page<Permission> findAll() {
        return permissionService.findAll(0, 2, "id", "DESC");
    }
}
