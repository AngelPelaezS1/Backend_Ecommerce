package com.tienda.bolsos.curso.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Order {

    private UUID id;
    private LocalDateTime dateCreated;
    private List<OrderProduct> orderProducts;
    private OrderState orderState;
    private UUID userEntityId;
    private BigDecimal totalPrice;         // total congelado al confirmar
    private LocalDateTime confirmedAt;     // fecha de confirmación/pago
    private LocalDateTime dateUpdated;     // auditoría simple

    public Order() {
        orderProducts = new ArrayList<>();
    }

    public BigDecimal getTotalOrderPrice(){
        return this.orderProducts.stream().map(orderProduct -> orderProduct.getTotalItem()).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
