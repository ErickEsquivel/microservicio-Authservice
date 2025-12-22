package com.ProyectoEjemplo.Ejemplo.authService.Service.ServicesImpl;

import com.ProyectoEjemplo.Ejemplo.authService.Repository.UserRepository;
import com.ProyectoEjemplo.Ejemplo.authService.Service.UserService;
import com.ProyectoEjemplo.Ejemplo.authService.entity.User;

import java.util.Optional;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
