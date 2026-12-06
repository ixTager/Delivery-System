package com.ixtager.deliverysystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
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
    @Column(name = "unique_id")
    private String uniqueId;

    @Column(name = "boxNumber")
    private Integer boxNumber;

    @OneToMany
    @Builder.Default
    private List<Product> products = new ArrayList<>();
}
