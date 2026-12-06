package com.ixtager.deliverysystem.service.product;

import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.jpa.ProductRepository;
import com.ixtager.deliverysystem.request.product.ProductCreateRequest;
import com.ixtager.deliverysystem.request.product.ProductUpdateRequest;
import com.ixtager.deliverysystem.util.ProductUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {
    private final ProductUtil productUtil;
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductByName(String name) {
        return productRepository.findProductByName(name)
                .orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductByUniqueId(String uniqueId) {
        return productRepository.findProductByUniqueId(uniqueId)
                .orElse(null);
    }

    @Override
    @Transactional
    public Product createProduct(ProductCreateRequest productCreateRequest) {
        Product product = Product.builder()
                .uniqueId(UUID.randomUUID().toString())
                .name(productCreateRequest.getProductName())
                .description(productCreateRequest.getProductDescription())
                .price(productCreateRequest.getProductPrice())
                .build();
        return productRepository.save(product);
    }

    @Override
    @Transactional
    public Product updateProduct(Long id, ProductUpdateRequest productUpdateRequest) {
        Product foundedProduct = productRepository.findById(id)
                .orElse(null);
        if (foundedProduct == null) return null;
        productUtil.setNewDataToProduct(foundedProduct, productUpdateRequest);
        return productRepository.save(foundedProduct);
    }

    @Override
    @Transactional
    public boolean deleteProductById(Long id) {
        boolean exists = productRepository.existsById(id);
        if (!exists) return false;
        productRepository.deleteById(id);
        return true;
    }

    @Override
    @Transactional
    public boolean deleteProductByUniqueId(String uniqueId) {
        boolean exists = productRepository.existsProductByUniqueId(uniqueId);
        if (!exists) return false;
        productRepository.deleteProductByUniqueId(uniqueId);
        return true;
    }
}
