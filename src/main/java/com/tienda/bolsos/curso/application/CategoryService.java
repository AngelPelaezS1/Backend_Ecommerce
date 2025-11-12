package com.tienda.bolsos.curso.application;

import com.tienda.bolsos.curso.domain.model.Category;
import com.tienda.bolsos.curso.domain.port.ICategoryRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class CategoryService {

    private final ICategoryRepository iCategoryRepository;

    public CategoryService(ICategoryRepository iCategoryRepository) {
        this.iCategoryRepository = iCategoryRepository;
    }

    public Category save (Category category){
        return iCategoryRepository.save(category);
    }

    public Iterable<Category> findAll(){
        return iCategoryRepository.findAll();
    }

    public Category findById(UUID id){
        return iCategoryRepository.findById(id);
    }

    public void deleteById(UUID id){
        iCategoryRepository.deleteByID(id);
    }

    public Category update(UUID id, Category category) {
        Category existing = iCategoryRepository.findById(id);
        if (existing == null) {
            throw new RuntimeException("Category with id " + id + " not found");
        }

        existing.setName(category.getName());

        existing.setDateUpdated(LocalDateTime.now());
        return iCategoryRepository.save(existing);
    }
}
