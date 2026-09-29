package com.example.teacher.mocks;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.teacher.model.Role;
import com.example.teacher.model.User;
import com.example.teacher.repository.IUserRepository;
import com.example.teacher.service.IRoleService;
import com.example.teacher.service.impl.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock 
    private IRoleService roleService;
    @Mock
    private IUserRepository userRepository;
    
    @InjectMocks
    private UserServiceImpl userServiceImpl;

    @Test
    void shouldReturnAllUsers() {
        // Arrange
        List<User> users = List.of(
            User.builder()
                .name("User1")
                .email("user1@gmail.com")
                .password("123")
                .build(),
            User.builder()
                .name("User2")
                .email("user2@gmail.com")
                .password("123")
                .build(),
            User.builder()
                .name("User3")
                .email("user3@gmail.com")
                .password("123")
                .build(),
            User.builder()
                .name("User4")
                .email("user4@gmail.com")
                .password("123")
                .build()
        );

        when(userRepository.findAll()).thenReturn(users);

        // Act
        List<User> foundUsers = userServiceImpl.findAll();

        // Assert
        assertNotNull(foundUsers);
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void shouldCreateUserWhereAllDataIsValid() {
        // Arrange
        User userInput = User.builder()
                .name("User1")
                .email("user1@gmail.com")
                .password("123")
                .build();
        
        User userCreated = User.builder()
                .id(1)
                .name("User1")
                .email("user1@gmail.com")
                .password("123")
                .build();

        Role role = Role.builder()
                .id(1)
                .name("Role1")
                .build();

        when(roleService.findById(1)).thenReturn(Optional.of(role));
        when(userRepository.save(userInput)).thenReturn(userCreated);
        
        // Act
        User savedUser = userServiceImpl.create(userInput, role.getId());
        
        // Assert
        assertNotNull(savedUser);
        verify(roleService, times(1)).findById(1);
        verify(userRepository, times(1)).save(userInput);
    }


    @Test
    void shouldCreateUserWithRoleInexistent() {
        // Arrange
        User userInput = User.builder()
                .name("User1")
                .email("user1@gmail.com")
                .password("123")
                .build();
        
        User userCreated = User.builder()
                .id(1)
                .name("User1")
                .email("user1@gmail.com")
                .password("123")
                .build();

        when(roleService.findById(1)).thenReturn(Optional.empty());
        when(userRepository.save(userInput)).thenReturn(userCreated);
        
        // Act
        User savedUser = userServiceImpl.create(userInput, 1);
        
        // Assert
        assertNotNull(savedUser);
        assertNull(savedUser.getRole());
        verify(roleService, times(1)).findById(1);
        verify(userRepository, times(1)).save(userInput);
    }

}
