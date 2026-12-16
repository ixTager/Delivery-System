package com.ixtager.deliverysystem.service.order;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.entity.Order;
import com.ixtager.deliverysystem.entity.OrderStatus;
import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.jpa.OrderRepository;
import com.ixtager.deliverysystem.request.order.OrderCreateRequest;
import com.ixtager.deliverysystem.request.order.OrderUpdateRequest;
import com.ixtager.deliverysystem.util.OrderUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {
    private final OrderRepository orderRepository;
    private final OrderUtil orderUtil;

    @Override
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findOrdersByOrderStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findOrderById(id)
                .orElse(null);
    }

    @Override
    @Transactional
    public Order setOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findOrderById(id)
                .orElse(null);
        if (order == null) return null;
        order.setOrderStatus(status);
        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order createOrder(OrderCreateRequest orderCreateRequest) {
        Order newOrder = Order.builder()
                .uniqueOrderId(UUID.randomUUID().toString())
                .description(orderCreateRequest.getDescription())
                .orderStatus(OrderStatus.COOKING)
                .build();
        return orderRepository.save(newOrder);
    }

    @Override
    @Transactional
    public Order addBoxToOrder(Long orderId, Box box) {
        Order foundedOrder = orderRepository.findOrderById(orderId)
                .orElse(null);
        if (foundedOrder == null) return null;
        foundedOrder.getBoxes().add(box);
        return orderRepository.save(foundedOrder);
    }

    @Override
    @Transactional
    public Order addOutsideProductToOrder(Long orderId, Product product) {
        Order foundedOrder = orderRepository.findOrderById(orderId)
                .orElse(null);
        if (foundedOrder == null) return null;
        foundedOrder.getOutsideProducts().add(product);
        return orderRepository.save(foundedOrder);
    }

    @Override
    @Transactional
    public Order updateOrder(Long id, OrderUpdateRequest orderUpdateRequest) {
        Order foundedOrder = orderRepository.findOrderById(id)
                .orElse(null);
        if (foundedOrder == null) return null;
        Order newOrder = orderUtil.setNewDataToOrder(foundedOrder, orderUpdateRequest);
        return orderRepository.save(newOrder);
    }

    @Override
    @Transactional
    public boolean deleteOrder(Long id) {
        boolean exists = orderRepository.existsById(id);
        if (!exists) return false;
        orderRepository.deleteOrderById(id);
        return true;
    }
}
