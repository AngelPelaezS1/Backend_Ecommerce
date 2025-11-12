package com.tienda.bolsos.curso.infrastructure.mapper;

import com.tienda.bolsos.curso.domain.model.OrderProduct;
import com.tienda.bolsos.curso.infrastructure.entity.OrderProductEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderProductMapper {

    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "quantity", target = "quantity"),
                    @Mapping(source = "price", target = "price"),
                    @Mapping(source = "productId", target = "productId"),
                    @Mapping(source = "orderEntity.id", target = "orderEntityId")

            }
    )
    OrderProduct toOrderProduct(OrderProductEntity orderProductEntity);
    List<OrderProduct> toOrderProductList(Iterable<OrderProductEntity> orderProductEntities);

    @InheritInverseConfiguration
    @Mapping(target = "orderEntity", ignore = true)
    OrderProductEntity toOrderProductEntity(OrderProduct orderProduct);
}
