package com.example.teacher.service.impl;

import com.example.teacher.model.Role;
import com.example.teacher.repository.IRoleRepository;
import com.example.teacher.service.IRoleService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {

    private final IRoleRepository roleRepository;

    @Override 
    public Page<Role> findAll(int page, int size, String orderBy, String direction) {
        log.info("Fetching all roles");
        Sort sort = Sort.by(Direction.fromString(direction), orderBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return roleRepository.findAll(pageable);
    }

    @Override
    public Optional<Role> findById(Integer id) {
        log.info("Finding role by id: {}", id);
        return roleRepository.findById(id);
    }

    @Override 
    public Role create(Role role) {
        return roleRepository.save(role);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public List<Role> createAll(List<Role> roles) {
        List<Role> savedRoles = new ArrayList<>();
        for (Role role : roles) {
            if (role.getName().startsWith("error")) {
                throw new RuntimeException();
            }
            log.info("Saving role with name: {}", role.getName());
            savedRoles.add(this.create(role));
        }
        return savedRoles;
    }
}
