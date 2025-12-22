package com.ProyectoEjemplo.Ejemplo.authService.Service;

import com.ProyectoEjemplo.Ejemplo.authService.entity.User;

import java.util.Optional;

public interface UserService {

    Optional<User> findByUsername (String username);

    User save(User user);

    boolean existsByUsername(String username);

}
