package com.tienda.bolsos.curso.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_products")
@Getter
@Setter
@NoArgsConstructor
public class OrderProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(precision = 10, scale = 0, nullable = false)
    private BigDecimal quantity;   // siempre 1, escala 0 te vale

    @Column(precision = 15, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @ManyToOne
    private OrderEntity orderEntity;
}
