package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.repository.IUserRepository;
import com.example.repository.impl.UserRepositoryImpl;
import com.example.repository.IRoutineRepository;
import com.example.repository.impl.RoutineRepositoryImpl;
import com.example.service.IUserService;
import com.example.service.impl.UserServiceImpl;
import com.example.service.IRoutineService;
import com.example.service.impl.RoutineServiceImpl;


@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {

    @Bean(name="userRepository", initMethod = "init", destroyMethod = "destroy")
    public IUserRepository userRepository() {
        return new UserRepositoryImpl();
    }

    @Bean(name="routineRepository", initMethod = "init", destroyMethod = "destroy")
    public IRoutineRepository routineRepository() {
        return new RoutineRepositoryImpl();
    }

    @Bean(name="userServiceImpl")
    public IUserService userService(IUserRepository userRepository) {
        return new UserServiceImpl(userRepository);
    }

    @Bean(name="routineServiceImpl")
    public IRoutineService routineService(IRoutineRepository routineRepository) {
        return new RoutineServiceImpl(routineRepository);
    }
}
