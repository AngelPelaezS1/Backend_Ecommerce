package com.tienda.bolsos.curso.domain.port;

import com.tienda.bolsos.curso.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface IProductRepository {
    Product save(Product product);
    Iterable<Product> findAll();
    List<Product> findByBrand(String brand);
    List<Product> findByColor(String color);
    List<Product> findByCategoryId(UUID categoryId);
    Product findById(UUID id);
    void deletedById(UUID id);
}
