package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-types")
public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService service;

    // GET All with Pagination
    @GetMapping
    public Page<EncouragementType> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementType> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST (Create)
    @PostMapping
    public EncouragementType create(@RequestBody EncouragementType encouragementType) {
        return service.create(encouragementType);
    }

    // PATCH (Update)
    @PatchMapping("/{id}")
    public ResponseEntity<EncouragementType> update(@PathVariable String id, @RequestBody EncouragementType encouragementType) {
        try {
            return ResponseEntity.ok(service.update(id, encouragementType));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
