package com.tienda.bolsos.curso.application;

import com.tienda.bolsos.curso.domain.model.Product;
import com.tienda.bolsos.curso.domain.port.IProductRepository;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ProductService {

    private final IProductRepository iProductRepository;
    private final UploadFile uploadFile; // <-- añadido

    public ProductService(IProductRepository iProductRepository, UploadFile uploadFile) { // <-- inyección
        this.iProductRepository = iProductRepository;
        this.uploadFile = uploadFile;
    }

    public Product save(Product product, MultipartFile multipartFile) {
        try {
            String imageUrl = uploadFile.upload(multipartFile); // <-- arreglado
            product.setUrlImage(imageUrl);
            product.setDateCreated(LocalDateTime.now());
            product.setDateUpdated(LocalDateTime.now());
            return iProductRepository.save(product);
        } catch (IOException e) {
            throw new RuntimeException("Error subiendo la imagen", e);
        }
    }

    public Iterable<Product> findAll() {
        return iProductRepository.findAll();
    }

    public Product findById(UUID id) {
        return iProductRepository.findById(id);
    }

    public void deleteById(UUID id) {
        Product existing = iProductRepository.findById(id);
        if (existing == null) {
            throw new RuntimeException("Product with id " + id + " not found");
        }

        // Borrar imagen asociada (si no es la default)
        String imageUrl = existing.getUrlImage();
        if (imageUrl != null && !imageUrl.endsWith("/default.jpg")) {
            String fileName = imageUrl.substring(imageUrl.lastIndexOf('/') + 1);
            uploadFile.delete(fileName);
        }

        // Borrar producto de la base de datos
        iProductRepository.deletedById(id);
    }

    public List<Product> findByBrand(String brand) {
        return iProductRepository.findByBrand(brand);
    }

    public List<Product> findByColor(String color) {
        return iProductRepository.findByColor(color);
    }

    public List<Product> findByCategory(UUID categoryId) {
        return iProductRepository.findByCategoryId(categoryId);
    }

    public Product updateById(UUID id, Product product, MultipartFile multipartFile) {

        Product existing = iProductRepository.findById(id);
        if (existing == null) throw new RuntimeException("Product with id " + id + " not found");

        // Campos
        existing.setName(product.getName());
        existing.setBrand(product.getBrand());
        existing.setModel(product.getModel());
        existing.setColor(product.getColor());
        existing.setMaterial(product.getMaterial());
        existing.setDimensions(product.getDimensions());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setCategoryId(product.getCategoryId());

        // Imagen (si viene una nueva)
        try {
            if (multipartFile != null && !multipartFile.isEmpty()) {
                String oldUrl = existing.getUrlImage();
                if (oldUrl != null && !oldUrl.endsWith("/default.jpg")) {
                    String oldFileName = oldUrl.substring(oldUrl.lastIndexOf('/') + 1);
                    uploadFile.delete(oldFileName);
                }
                String newUrl = uploadFile.upload(multipartFile);
                existing.setUrlImage(newUrl);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error actualizando la imagen", e);
        }
        existing.setDateUpdated(LocalDateTime.now());
        return iProductRepository.save(existing);
    }
}
