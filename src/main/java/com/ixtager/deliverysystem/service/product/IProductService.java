package com.ixtager.deliverysystem.service.product;

import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.request.product.ProductCreateRequest;
import com.ixtager.deliverysystem.request.product.ProductUpdateRequest;

public interface IProductService {
    Product getProductById(Long id);
    Product getProductByName(String name);
    Product getProductByUniqueId(String uniqueId);

    Product createProduct(ProductCreateRequest productCreateRequest);

    Product updateProduct(Long id, ProductUpdateRequest productUpdateRequest);

    boolean deleteProductById(Long id);
    boolean deleteProductByUniqueId(String uniqueId);
}
