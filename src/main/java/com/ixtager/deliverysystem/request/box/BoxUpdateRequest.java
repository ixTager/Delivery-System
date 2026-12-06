package com.ixtager.deliverysystem.request.box;

import com.ixtager.deliverysystem.entity.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BoxUpdateRequest {
    private Integer boxNumber;
    private List<Product> productList;
}
