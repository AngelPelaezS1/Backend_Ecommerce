package com.tienda.bolsos.curso.infrastructure.rest;

import com.tienda.bolsos.curso.application.CategoryService;
import com.tienda.bolsos.curso.domain.model.Category;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/category")
//para imprimir logs sin estar poniendo prints
@Slf4j
// http://localhost:8085/api/v1/category
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // http://localhost:8085/api/v1/category/save
    @PostMapping("/save")
    public ResponseEntity<Category> save(@RequestBody Category category){
        return new ResponseEntity<>(categoryService.save(category), HttpStatus.CREATED);
    }

    // http://localhost:8085/api/v1/category/findAll
    @GetMapping("/findAll")
    public ResponseEntity<Iterable<Category>> findAll(){
        return ResponseEntity.ok(categoryService.findAll());
    }

    // http://localhost:8085/api/v1/category/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Category> findById(@PathVariable UUID id){
        return ResponseEntity.ok(categoryService.findById(id));
    }

    // http://localhost:8085/api/v1/category/{id}/delete
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<HttpStatus> deleteById(@PathVariable UUID id){
        categoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // http://localhost:8085/api/v1/category/{id}/update
    @PutMapping("/{id}/update")
    public ResponseEntity<Category> update(@PathVariable UUID id, @RequestBody Category category){
        return ResponseEntity.ok(categoryService.update(id, category));
    }
}



