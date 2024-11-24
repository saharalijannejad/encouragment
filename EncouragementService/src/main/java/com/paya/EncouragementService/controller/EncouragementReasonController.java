package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.service.EncouragementReasonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-reasons")
@Tag(name = "Encouragement Reasons", description = "API for managing Encouragement Reasons")
public class EncouragementReasonController {

    @Autowired
    private EncouragementReasonService service;

    @Operation(summary = "Get all Encouragement Reasons with filtering and pagination")
    @GetMapping
    public Page<EncouragementReason> getAll(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            Pageable pageable) {
        return service.getAll(title, isActive, pageable);
    }

    @Operation(summary = "Get Encouragement Reason by ID")
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReason> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new Encouragement Reason")
    @PostMapping
    public EncouragementReason create(@RequestBody EncouragementReason encouragementReason) {
        return service.create(encouragementReason);
    }

    @Operation(summary = "Update an existing Encouragement Reason")
    @PatchMapping("/{id}")
    public ResponseEntity<EncouragementReason> update(@PathVariable String id, @RequestBody EncouragementReason encouragementReason) {
        try {
            return ResponseEntity.ok(service.update(id, encouragementReason));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete an Encouragement Reason")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
