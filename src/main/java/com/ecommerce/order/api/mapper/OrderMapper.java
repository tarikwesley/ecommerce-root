package com.ecommerce.order.api.mapper;

import com.ecommerce.order.api.domain.model.Address;
import com.ecommerce.order.api.domain.model.Order;
import com.ecommerce.order.api.domain.model.OrderItem;
import com.ecommerce.order.api.domain.model.PaymentInfo;
import com.ecommerce.order.api.dto.request.AddressRequest;
import com.ecommerce.order.api.dto.request.OrderItemRequest;
import com.ecommerce.order.api.dto.request.OrderRequest;
import com.ecommerce.order.api.dto.request.PaymentInfoRequest;
import com.ecommerce.order.api.dto.response.AddressResponse;
import com.ecommerce.order.api.dto.response.OrderItemResponse;
import com.ecommerce.order.api.dto.response.OrderResponse;
import com.ecommerce.order.api.dto.response.PaymentInfoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toEntity(OrderRequest orderRequest);

    OrderResponse toResponse(Order order);

    OrderItem toEntity(OrderItemRequest orderItemRequest);

    OrderItemResponse toResponse(OrderItem orderItem);

    Address toEntity(AddressRequest addressRequest);

    AddressResponse toResponse(Address address);

    PaymentInfo toEntity(PaymentInfoRequest paymentInfoRequest);

    PaymentInfoResponse toResponse(PaymentInfo paymentInfo);
}
