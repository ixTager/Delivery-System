package com.ixtager.deliverysystem.util;

import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.request.product.ProductUpdateRequest;
import org.springframework.stereotype.Service;

@Service
public class ProductUtil {
    public Product setNewDataToProduct(Product target, ProductUpdateRequest productUpdateRequest) {
        if (target == null)
            throw new IllegalArgumentException("Target object is null");
        if (productUpdateRequest == null)
            throw new IllegalArgumentException("Destination object is null");

        target.setName(productUpdateRequest.getProductName());
        target.setDescription(productUpdateRequest.getProductDescription());
        target.setPrice(productUpdateRequest.getProductPrice());
        return target;
    }
}
