package com.ixtager.deliverysystem.util;

import com.ixtager.deliverysystem.entity.Order;
import com.ixtager.deliverysystem.request.order.OrderUpdateRequest;
import org.springframework.stereotype.Service;

@Service
public class OrderUtil {
    public Order setNewDataToOrder(Order target, OrderUpdateRequest orderUpdateRequest) {
        if (target == null)
            throw new IllegalArgumentException("Target is null");
        if (orderUpdateRequest == null)
            throw new IllegalArgumentException("OrderUpdateRequest is null");

        target.setOrderStatus(orderUpdateRequest.getOrderStatus());
        target.setBoxes(orderUpdateRequest.getBoxes());
        target.setOutsideProducts(orderUpdateRequest.getOutsideProducts());

        return target;
    }
}
