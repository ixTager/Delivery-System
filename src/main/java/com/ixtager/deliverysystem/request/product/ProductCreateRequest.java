package com.ixtager.deliverysystem.request.product;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductCreateRequest {
    private String productName;
    private String productDescription;
    private BigDecimal productPrice;
}
