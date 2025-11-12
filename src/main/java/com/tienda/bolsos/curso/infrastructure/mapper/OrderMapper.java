package com.tienda.bolsos.curso.infrastructure.mapper;

import com.tienda.bolsos.curso.domain.model.Order;
import com.tienda.bolsos.curso.infrastructure.entity.OrderEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import java.util.List;

@Mapper(componentModel = "spring", uses = OrderProductMapper.class)
public interface OrderMapper {

    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "dateCreated", target = "dateCreated"),
                    @Mapping(source = "orderState", target = "orderState"),
                    @Mapping(source = "userEntity.id", target = "userEntityId"),
                    @Mapping(source = "totalPrice", target = "totalPrice"),
                    @Mapping(source = "confirmedAt", target = "confirmedAt"),
                    @Mapping(source = "dateUpdated", target = "dateUpdated"),
                    @Mapping(source = "orderProducts", target = "orderProducts")

            }
    )

    Order toOrder(OrderEntity orderEntity);
    List<Order> toOrderList(Iterable<OrderEntity> orderEntities);

    @InheritInverseConfiguration
    @Mapping(target = "userEntity.id", source = "userEntityId") // <-- ESTA es la clave
    @Mapping(target = "orderProducts", ignore = false)
    OrderEntity toOrderEntity(Order order);
}
