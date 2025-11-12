package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.infrastructure.entity.CategoryEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ICategoryCrudRepository extends CrudRepository<CategoryEntity, UUID> {
}
