package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.domain.model.Product;
import com.tienda.bolsos.curso.domain.port.IProductRepository;
import com.tienda.bolsos.curso.infrastructure.mapper.ProductMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public class ProductCrudRepositoryImpl implements IProductRepository {

    private final IProductCrudRepository iProductCrudRepository;
    private final ProductMapper productMapper;

    public ProductCrudRepositoryImpl(IProductCrudRepository iProductCrudRepository, ProductMapper productMapper) {
        this.iProductCrudRepository = iProductCrudRepository;
        this.productMapper = productMapper;
    }

    @Override
    public Product save(Product product) {
        return productMapper.toProduct(iProductCrudRepository.save(productMapper.toProductEntity(product)));
    }

    @Override
    public Iterable<Product> findAll() {
        return productMapper.toProductList(iProductCrudRepository.findAll());
    }

    @Override
    public List<Product> findByBrand(String brand) {
        return productMapper.toProductList(
                iProductCrudRepository.findByBrandIgnoreCaseContaining(brand)
        );
    }

    @Override
    public List<Product> findByColor(String color) {
        return productMapper.toProductList(
                iProductCrudRepository.findByColorIgnoreCaseContaining(color)
        );
    }

    @Override
    public List<Product> findByCategoryId(UUID categoryId) {
        return productMapper.toProductList(
                iProductCrudRepository.findByCategoryEntityId(categoryId)
        );
    }

    @Override
    public Product findById(UUID id) {
        return productMapper.toProduct(iProductCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Product with id " +id+ " , does not exist.")
        ));
    }

    @Override
    public void deletedById(UUID id) {
        iProductCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Product with id " +id+ " , does not exist.")
        );
        iProductCrudRepository.deleteById(id);
    }
}
