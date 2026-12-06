package com.ixtager.deliverysystem.controller;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.request.box.BoxCreateRequest;
import com.ixtager.deliverysystem.request.box.BoxUpdateRequest;
import com.ixtager.deliverysystem.service.box.IBoxService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/boxes")
public class BoxController {
    private final IBoxService boxService;

    @GetMapping
    public ResponseEntity<List<Box>> getAllBoxes() {
        return ResponseEntity.ok().body(boxService.getAllBoxes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Box> getBoxById(@PathVariable Long id) {
        Box foundedBox = boxService.getBoxById(id);
        if (foundedBox == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(foundedBox);
    }

    @PostMapping
    public ResponseEntity<Box> createBox(@RequestBody BoxCreateRequest boxCreateRequest) {
        return ResponseEntity.ok().body(boxService.createBox(boxCreateRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Box> updateBox(@PathVariable Long id,
                                         @RequestBody BoxUpdateRequest boxUpdateRequest) {
        Box newBox = boxService.updateBox(id, boxUpdateRequest);
        if (newBox == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(newBox);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Box> deleteBox(@PathVariable Long id) {
        boolean isDeleted = boxService.deleteBox(id);
        if (!isDeleted) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(boxService.getBoxById(id));
    }
}
