package com.example.teacher.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.teacher.model.Permission;
import com.example.teacher.repository.IPermissionRepository;
import com.example.teacher.service.IPermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements IPermissionService {

    private final IPermissionRepository permissionRepository;

    @Override
    public Page<Permission> findAll(int page, int size, String orderBy, String direction) {
        log.info("Fetching all permissions");
        Sort sort = Sort.by(Direction.fromString(direction), orderBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return permissionRepository.findAll(pageable);
    }
    
}
