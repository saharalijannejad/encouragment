package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.service.EncouragementReasonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/encouragement-reasons")
public class EncouragementReasonController {

    @Autowired
    private EncouragementReasonService service;

    // GET All with Pagination
    @GetMapping
    public Page<EncouragementReason> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReason> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST (Create)
    @PostMapping
    public EncouragementReason create(@RequestBody EncouragementReason encouragementReason) {
        return service.create(encouragementReason);
    }

    // PATCH (Update)
    @PatchMapping("/{id}")
    public ResponseEntity<EncouragementReason> update(@PathVariable String id, @RequestBody EncouragementReason encouragementReason) {
        try {
            return ResponseEntity.ok(service.update(id, encouragementReason));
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
