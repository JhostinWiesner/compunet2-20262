package com.example.teacher.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.teacher.model.Role;
import com.example.teacher.service.IRoleService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {
    private final IRoleService roleService;

    @GetMapping
    public Page<Role> findAll() {
        return roleService.findAll(0, 2, "id", "DESC");
    }

    @GetMapping("/save")
    public Role create() {
        Role role = Role.builder().name("NewAdminRole").build();
        return roleService.create(role);
    }

    @GetMapping("/saveAll")
    public List<Role> createAll() {
        List<Role> rolesToSave = List.of(
            Role.builder().name("NewAdminRole").build(),
            Role.builder().name("NewAdminRole1").build(),
            Role.builder().name("NewAdminRole2").build(),
            Role.builder().name("error-role").build(),
            Role.builder().name("NewAdminRole3").build()
        );

        return roleService.createAll(rolesToSave);
    }
    
}
