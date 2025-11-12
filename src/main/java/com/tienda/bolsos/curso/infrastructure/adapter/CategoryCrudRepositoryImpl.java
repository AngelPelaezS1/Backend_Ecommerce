package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.domain.model.Category;
import com.tienda.bolsos.curso.domain.port.ICategoryRepository;
import com.tienda.bolsos.curso.infrastructure.mapper.CategoryMapper;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class CategoryCrudRepositoryImpl implements ICategoryRepository {

    private final ICategoryCrudRepository iCategoryCrudRepository;
    private final CategoryMapper categoryMapper;

    public CategoryCrudRepositoryImpl(ICategoryCrudRepository iCategoryCrudRepository, CategoryMapper categoryMapper) {
        this.iCategoryCrudRepository = iCategoryCrudRepository;
        this.categoryMapper = categoryMapper;
    }


    @Override
    public Category save(Category category) {
        return categoryMapper.toCategory(iCategoryCrudRepository.save(categoryMapper.toCategoryEntity(category)));
    }

    @Override
    public Iterable<Category> findAll() {
        return categoryMapper.toCategoryList(iCategoryCrudRepository.findAll());
    }

    @Override
    public Category findById(UUID id) {
        return categoryMapper.toCategory(iCategoryCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Category with id: " +id+ ", does not exist.")
        ));
    }

    @Override
    public void deleteByID(UUID id) {
        iCategoryCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Category with id " +id+ " , does not exist.")
        );
        iCategoryCrudRepository.deleteById(id);
    }
}
