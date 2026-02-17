package com.ecommerce.order.service;

import com.ecommerce.order.domain.event.EventType;
import com.ecommerce.order.domain.model.Order;
import com.ecommerce.order.domain.model.OrderStatus;
import com.ecommerce.order.domain.model.exception.OrderNotFoundException;
import com.ecommerce.order.domain.model.exception.OutOffStockException;
import com.ecommerce.order.dto.request.OrderRequest;
import com.ecommerce.order.dto.response.OrderResponse;
import com.ecommerce.order.mapper.OrderMapper;
import com.ecommerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final OrderEventPublisher orderEventPublisher;

    public OrderResponse createNewOrder(OrderRequest orderRequest) {
        final Order order = orderMapper.toEntity(orderRequest);
        final boolean isStock = Math.random() > 0.5;
        order.calculateTotalAmount();

        if (!isStock) {
            order.setStatus(OrderStatus.FAILED);
            orderEventPublisher.publishOrderEvent(order, EventType.ORDER_FAILED);
            throw new OutOffStockException("Out of stock");
        }

        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
        orderEventPublisher.publishOrderEvent(order, EventType.ORDER_CREATED);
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
        orderEventPublisher.publishOrderEvent(order, EventType.ORDER_CANCELLED);
        return orderMapper.toResponse(order);
    }
}
