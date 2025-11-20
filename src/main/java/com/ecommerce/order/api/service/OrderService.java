package com.ecommerce.order.api.service;

import com.ecommerce.order.api.domain.model.Order;
import com.ecommerce.order.api.domain.model.OrderStatus;
import com.ecommerce.order.api.domain.model.exception.OrderNotFoundException;
import com.ecommerce.order.api.domain.model.exception.OutOffStockException;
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
        final boolean isStock = Math.random() > 0.5;
        if (!isStock) {
            throw new OutOffStockException("Out of stock");
        }
        final Order order = orderMapper.toEntity(orderRequest);
        order.calculateTotalAmount();
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    public List<OrderResponse> findAllOrders() {
        final List<Order> allOrders = orderRepository.findAll();
        return allOrders.stream().map(orderMapper::toResponse).toList();
    }

    public OrderResponse findByIdOrder(String id) {
        return orderRepository.findById(id)
                .map(orderMapper::toResponse)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
    }

    public List<OrderResponse> findByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId)
                .stream().map(orderMapper::toResponse).toList();
    }

    public OrderResponse cancelOrder(String id) {
        final Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }
}
