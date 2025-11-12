package com.tienda.bolsos.curso.application;

import com.tienda.bolsos.curso.domain.model.Order;
import com.tienda.bolsos.curso.domain.model.OrderState;
import com.tienda.bolsos.curso.domain.port.IOrderRepository;

import java.util.List;
import java.util.UUID;

public class OrderService {

    private final IOrderRepository iOrderRepository;

    public OrderService(IOrderRepository iOrderRepository) {
        this.iOrderRepository = iOrderRepository;
    }

    public Order save(Order order){
        return this.iOrderRepository.save(order);
    }

    public Iterable<Order> findAll(){
        return this.iOrderRepository.findAll();
    }

    public List<Order> findByUserId(UUID id){
        return this.iOrderRepository.findByUserId(id);
    }

    public void updateStateById(UUID id, OrderState state){
        this.iOrderRepository.updateStateById(id, state);
    }

    public Order findById(UUID id){
        return this.iOrderRepository.findById(id);
    }
}

