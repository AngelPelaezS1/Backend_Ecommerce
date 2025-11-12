package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.infrastructure.entity.ProductEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface IProductCrudRepository extends CrudRepository<ProductEntity, UUID> {

    List<ProductEntity> findByBrandIgnoreCaseContaining(String brand);
    List<ProductEntity> findByColorIgnoreCaseContaining(String color);
    List<ProductEntity> findByCategoryEntityId(UUID categoryId);
}
