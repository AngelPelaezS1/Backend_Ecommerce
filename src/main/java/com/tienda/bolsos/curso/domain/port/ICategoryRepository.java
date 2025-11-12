package com.tienda.bolsos.curso.domain.port;

import com.tienda.bolsos.curso.domain.model.Category;

import java.util.UUID;

public interface ICategoryRepository {
    Category save(Category category);
    Iterable<Category> findAll();
    Category findById(UUID id);
    void deleteByID(UUID id);
}
