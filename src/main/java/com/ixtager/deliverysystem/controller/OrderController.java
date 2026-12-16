package com.ixtager.deliverysystem.controller;

import com.ixtager.deliverysystem.entity.Order;
import com.ixtager.deliverysystem.request.order.OrderCreateRequest;
import com.ixtager.deliverysystem.request.order.OrderUpdateRequest;
import com.ixtager.deliverysystem.service.order.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final IOrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        if (order == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(order);
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderCreateRequest orderCreateRequest) {
        Order order = orderService.createOrder(orderCreateRequest);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id,
                                             @RequestBody OrderUpdateRequest orderUpdateRequest) {
        Order order = orderService.updateOrder(id, orderUpdateRequest);
        if (order == null) return ResponseEntity.notFound().build();
        return  ResponseEntity.ok(order);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        boolean result = orderService.deleteOrder(id);
        if (!result) return  ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }
}
