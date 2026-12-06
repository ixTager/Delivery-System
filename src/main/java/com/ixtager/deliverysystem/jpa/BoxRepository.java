package com.ixtager.deliverysystem.jpa;

import com.ixtager.deliverysystem.entity.Box;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BoxRepository extends JpaRepository<Box, Long> {
    Optional<Box> findBoxById(Long id);
    Optional<Box> findBoxByBoxNumber(Integer number);
}
