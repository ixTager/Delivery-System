package com.ixtager.deliverysystem.jpa;

import com.ixtager.deliverysystem.entity.Box;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BoxRepository extends JpaRepository<Box, Long> {
    List<Box> findBoxesByOrderId(Long orderId);
    Optional<Box> findBoxById(Long id);
    Optional<Box> findBoxByBoxNumber(Integer number);
}
