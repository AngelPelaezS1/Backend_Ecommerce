package com.tienda.bolsos.curso.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderProduct {

    private UUID id;
    private BigDecimal quantity;
    private BigDecimal price;
    private UUID productId;
    private UUID orderEntityId;

    public BigDecimal getTotalItem(){
        return this.price.multiply(quantity);
    }

    public void setQuantity(BigDecimal quantity) {
        if (quantity == null || quantity.compareTo(BigDecimal.ONE) != 0) {
            throw new IllegalArgumentException("Quantity must be exactly 1 for unique items.");
        }
        this.quantity = quantity;
    }

}
