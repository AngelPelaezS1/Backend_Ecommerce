package com.tienda.bolsos.curso.domain.port;

import com.tienda.bolsos.curso.domain.model.Order;
import com.tienda.bolsos.curso.domain.model.OrderState;

import java.util.List;
import java.util.UUID;

public interface IOrderRepository {
    Order save(Order order);
    Order findById(UUID id);
    Iterable<Order> findAll();
    List<Order> findByUserId(UUID userId);
    void updateStateById(UUID id, OrderState state);
}
