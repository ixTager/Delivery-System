package com.ixtager.deliverysystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "boxes")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Box extends ExternalEntity {
    @Column(name = "boxNumber", nullable = false)
    private Integer boxNumber;

    @Builder.Default
    @OneToMany(mappedBy = "box")
    private List<Product> products = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
