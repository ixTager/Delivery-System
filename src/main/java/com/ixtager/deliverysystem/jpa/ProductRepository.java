package com.ixtager.deliverysystem.jpa;

import com.ixtager.deliverysystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findProductByUniqueId(String uniqueId);
    Optional<Product> findProductByName(String productName);

    boolean existsProductByUniqueId(String uniqueId);

    void deleteProductById(Long id);
    void deleteProductByUniqueId(String uniqueId);
}
