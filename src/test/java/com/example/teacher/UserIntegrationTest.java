package com.example.teacher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.Timestamp;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.teacher.model.Role;
import com.example.teacher.model.User;
import com.example.teacher.repository.IRoleRepository;
import com.example.teacher.service.IUserService;

@SpringBootTest
@ActiveProfiles("test")
class UserIntegrationTest {
	@Autowired
	private IUserService userService;

	@Autowired
	private IRoleRepository roleRepository;

	@Test
	void contextLoads() {
	}

	@Test 
	void shouldCreateUserWhereAllDataIsValid() {
		Role role = roleRepository.findById(1).orElseGet(() -> roleRepository.save(Role.builder().name("TestRole").build()));
		User user = User.builder()
			.name("User1")
			.email("user123@gmail.com")
			.password("123")
			.createdAt(new Timestamp(System.currentTimeMillis()))
			.updatedAt(new Timestamp(System.currentTimeMillis()))
			.build();

		User createdUser = userService.create(user, role.getId());

		assertNotNull(createdUser);
		assertNotNull(createdUser.getId());
		assertEquals("User1", createdUser.getName());
	}

	@Test
	void shouldReturnAllUsers() {
		List<User> users = userService.findAll();

		assertNotNull(users);
		assertEquals(users.size(), 15);
	}

}
