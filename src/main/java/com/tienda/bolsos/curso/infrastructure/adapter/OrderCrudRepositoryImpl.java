package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.domain.model.Order;
import com.tienda.bolsos.curso.domain.model.OrderState;
import com.tienda.bolsos.curso.domain.port.IOrderRepository;
import com.tienda.bolsos.curso.infrastructure.entity.OrderEntity;
import com.tienda.bolsos.curso.infrastructure.mapper.OrderMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public class OrderCrudRepositoryImpl implements IOrderRepository {

    private final OrderMapper orderMapper;
    private final IOrderCrudRepository iOrderCrudRepository;

    public OrderCrudRepositoryImpl(OrderMapper orderMapper, IOrderCrudRepository iOrderCrudRepository) {
        this.orderMapper = orderMapper;
        this.iOrderCrudRepository = iOrderCrudRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity orderEntity = orderMapper.toOrderEntity(order);
        orderEntity.setTotalPrice(order.getTotalOrderPrice());

        orderEntity.getOrderProducts().forEach(
                orderProductEntity -> orderProductEntity.setOrderEntity(orderEntity)
        );

        return orderMapper.toOrder(iOrderCrudRepository.save(orderEntity));
    }

    @Override
    public Order findById(UUID id) {
        return orderMapper.toOrder(iOrderCrudRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Order with id: " +id+ ", does not exist.")
        ));
    }

    @Override
    public Iterable<Order> findAll() {
        return orderMapper.toOrderList(iOrderCrudRepository.findAll());
    }

    @Override
    public List<Order> findByUserId(UUID userId) {
        return orderMapper.toOrderList(iOrderCrudRepository.findByUserEntityId(userId));
    }

    @Override
    public void updateStateById(UUID id, OrderState state) {
        if(state.equals(OrderState.CANCELED)){
            iOrderCrudRepository.updateStateById(id, OrderState.CANCELED);
        }else{
            iOrderCrudRepository.updateStateById(id, OrderState.CONFIRMED);
        }
    }
}
