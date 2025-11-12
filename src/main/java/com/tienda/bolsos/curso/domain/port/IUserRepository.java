package com.tienda.bolsos.curso.domain.port;

import com.tienda.bolsos.curso.domain.model.User;

import java.util.UUID;

public interface IUserRepository {
    User save(User user);
    User findByEmail(String email);
    Iterable<User> findAll();
    User findByID(UUID uuid);
    void deletedById(UUID id);
}
