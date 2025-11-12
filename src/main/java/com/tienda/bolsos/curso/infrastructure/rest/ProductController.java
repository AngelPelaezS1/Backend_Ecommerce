package com.tienda.bolsos.curso.infrastructure.rest;

import com.tienda.bolsos.curso.application.ProductService;
import com.tienda.bolsos.curso.domain.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/admin/product")
@Slf4j
@CrossOrigin(origins = "http://localhost:4200/")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // http://localhost:8085/api/v1/admin/product/save
    @PostMapping("/save")
    public ResponseEntity<Product> save(@RequestParam("name") String name,
                                        @RequestParam("brand") String brand,
                                        @RequestParam("model") String model,
                                        @RequestParam("color") String color,
                                        @RequestParam("material") String material,
                                        @RequestParam("dimensions") String dimensions,
                                        @RequestParam("description") String description,
                                        @RequestParam("urlImage") String urlImage,
                                        @RequestParam("price") BigDecimal price,
                                        @RequestParam("userId") UUID userId,
                                        @RequestParam("categoryId") UUID categoryId,
                                        @RequestParam(value = "image", required = false) MultipartFile multipartFile
                                        ) {
        Product product = new Product();
        product.setName(name);
        product.setBrand(brand);
        product.setModel(model);
        product.setColor(color);
        product.setMaterial(material);
        product.setDimensions(dimensions);
        product.setDescription(description);
        product.setUrlImage(urlImage);
        product.setPrice(price);
        product.setUserId(userId);
        product.setCategoryId(categoryId);

        log.info("Nombre producto: {}", product.getName());
        return new ResponseEntity<>(productService.save(product, multipartFile), HttpStatus.CREATED);
    }

    // http://localhost:8085/api/v1/admin/product/findAll
    @GetMapping("/findAll")
    public ResponseEntity<Iterable<Product>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    // http://localhost:8085/api/v1/admin/product/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    // http://localhost:8085/api/v1/admin/product/{id}/delete
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<HttpStatus> delete(@PathVariable UUID id) {
        productService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // http://localhost:8085/api/v1/admin/product/{id}/update
    @PutMapping(value = "/{id}/update", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> update(
            @PathVariable UUID id,
            @ModelAttribute Product product, // <--- cambia esto (ya no RequestBody)
            @RequestParam(value = "image", required = false) MultipartFile multipartFile
    ) {
        return ResponseEntity.ok(productService.updateById(id, product, multipartFile));

    }
    // http://localhost:8085/api/v1/admin/product/findByBrand?brand=gucci
    @GetMapping("/findByBrand")
    public ResponseEntity<List<Product>> findByBrand(@RequestParam String brand) {
        return ResponseEntity.ok(productService.findByBrand(brand));
    }

    // http://localhost:8085/api/v1/admin/product/findByColor?color=gucci
    @GetMapping("/findByColor")
    public ResponseEntity<List<Product>> findByColor(@RequestParam String color) {
        return ResponseEntity.ok(productService.findByColor(color));
    }

    // http://localhost:8085/api/v1/admin/product/findByCategory?categoryId=7bd795e0-0257-437a-baac-269cff57ccdc
    @GetMapping("/findByCategory")
    public ResponseEntity<List<Product>> findByCategory(@RequestParam UUID categoryId) {
        return ResponseEntity.ok(productService.findByCategory(categoryId));
    }
}