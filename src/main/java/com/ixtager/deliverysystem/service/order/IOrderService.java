package com.ixtager.deliverysystem.service.order;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.entity.Order;
import com.ixtager.deliverysystem.entity.OrderStatus;
import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.request.order.OrderCreateRequest;
import com.ixtager.deliverysystem.request.order.OrderUpdateRequest;

import java.util.List;

public interface IOrderService {
    List<Order> getOrders();
    List<Order> getOrdersByStatus(OrderStatus status);
    Order getOrderById(Long id);
    Order setOrderStatus(Long id, OrderStatus status);
    Order createOrder(OrderCreateRequest orderCreateRequest);
    Order addBoxToOrder(Long orderId, Box box);
    Order addOutsideProductToOrder(Long orderId, Product product);
    Order updateOrder(Long id, OrderUpdateRequest orderUpdateRequest);
    boolean deleteOrder(Long id);
}
