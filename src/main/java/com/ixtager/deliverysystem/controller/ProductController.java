package com.ixtager.deliverysystem.controller;

import com.ixtager.deliverysystem.entity.Product;
import com.ixtager.deliverysystem.request.product.ProductUpdateRequest;
import com.ixtager.deliverysystem.service.product.IProductService;
import com.ixtager.deliverysystem.request.product.ProductCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final IProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok().body(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> showProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody ProductCreateRequest productCreateRequest) {
        Product newProduct = productService.createProduct(productCreateRequest);
        return ResponseEntity.ok(newProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @RequestBody ProductUpdateRequest productUpdateRequest) {
        Product updatedProduct = productService.updateProduct(id, productUpdateRequest);
        if (updatedProduct == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id) {
        boolean isDeleted = productService.deleteProductById(id);
        return isDeleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
