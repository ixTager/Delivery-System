package com.ixtager.deliverysystem.request.order;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.entity.OrderStatus;
import com.ixtager.deliverysystem.entity.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class OrderUpdateRequest {
    private OrderStatus orderStatus;
    private Set<Box> boxes;
    private Set<Product> outsideProducts;
}
