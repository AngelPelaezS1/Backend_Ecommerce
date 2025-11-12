package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.domain.model.OrderState;
import com.tienda.bolsos.curso.infrastructure.entity.OrderEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface IOrderCrudRepository extends CrudRepository<OrderEntity, UUID> {

    @Transactional
    @Modifying
    @Query("UPDATE OrderEntity o SET o.orderState = :state WHERE o.id = :id")
    void updateStateById(UUID id, OrderState state);

    List<OrderEntity> findByUserEntityId(UUID userId);
}
