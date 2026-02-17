package com.ecommerce.order.mapper;

import com.ecommerce.order.domain.event.OrderEvent;
import com.ecommerce.order.domain.model.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderEventMapper {

    OrderEvent toEvent(Order order);
}