package com.ecommerce.order.api.service;

import com.ecommerce.order.api.domain.model.Order;
import com.ecommerce.order.api.dto.request.OrderRequest;
import com.ecommerce.order.api.dto.response.OrderResponse;
import com.ecommerce.order.api.mapper.OrderMapper;
import com.ecommerce.order.api.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderResponse createNewOrder(OrderRequest orderRequest) {
        final Order order = orderMapper.toEntity(orderRequest);
        order.calculateTotalAmount();
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    public List<OrderResponse> findAllOrders() {
        List<Order> allOrders = orderRepository.findAll();
        return allOrders.stream().map(orderMapper::toResponse).toList();
    }
}
