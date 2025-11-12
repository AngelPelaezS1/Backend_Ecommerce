package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.infrastructure.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface IUserCrudRepository extends CrudRepository<UserEntity, UUID> {
}
