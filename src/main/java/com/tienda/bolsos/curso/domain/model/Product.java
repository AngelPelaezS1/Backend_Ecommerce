package com.tienda.bolsos.curso.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {

    private UUID id;
    private String name;
    private String brand;
    private String model;
    private String color;
    private String material;
    private String dimensions;
    private String description;
    private String urlImage;
    private BigDecimal price;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;

    private UUID userId;
    private UUID categoryId;
}