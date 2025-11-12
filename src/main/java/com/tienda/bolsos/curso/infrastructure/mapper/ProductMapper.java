package com.tienda.bolsos.curso.infrastructure.mapper;

import com.tienda.bolsos.curso.domain.model.Product;
import com.tienda.bolsos.curso.infrastructure.entity.ProductEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "name", target = "name"),
            @Mapping(source = "brand", target = "brand"),
            @Mapping(source = "model", target = "model"),
            @Mapping(source = "color", target = "color"),
            @Mapping(source = "material", target = "material"),
            @Mapping(source = "dimensions", target = "dimensions"),
            @Mapping(source = "description", target = "description"),
            @Mapping(source = "urlImage", target = "urlImage"),
            @Mapping(source = "price", target = "price"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(source = "dateUpdated", target = "dateUpdated"),
            @Mapping(source = "userEntity.id", target = "userId"),
            @Mapping(source = "categoryEntity.id", target = "categoryId")
    })
    Product toProduct(ProductEntity productEntity);

    List<Product> toProductList(Iterable<ProductEntity> productEntities);

    @InheritInverseConfiguration(name = "toProduct")
    @Mappings({
            // timestamps los pone Hibernate
            @Mapping(target = "dateCreated", ignore = true),
            @Mapping(target = "dateUpdated", ignore = true),
            // Asegura el mapeo de las relaciones a partir de los IDs del dominio
            @Mapping(target = "userEntity.id", source = "userId"),
            @Mapping(target = "categoryEntity.id", source = "categoryId")
    })
    ProductEntity toProductEntity(Product product);
}

