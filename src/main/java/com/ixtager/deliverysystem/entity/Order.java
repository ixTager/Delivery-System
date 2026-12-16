package com.ixtager.deliverysystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order extends ExternalEntity {
    @Column(name = "unique_id", unique = true, nullable = false)
    private String uniqueOrderId;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus orderStatus;

    @OneToMany(mappedBy = "order")
    private Set<Box> boxes = new HashSet<>();

    @OneToMany(mappedBy = "order")
    private Set<Product> outsideProducts = new HashSet<>();
}
