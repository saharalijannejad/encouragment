package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/encouragement-reason-types")
public class EncouragementReasonTypeController {

    private final EncouragementReasonTypeService service;

    @Autowired
    public EncouragementReasonTypeController(EncouragementReasonTypeService service) {
        this.service = service;
    }

    @Operation(summary = "Get all encouragement reason types with pagination and filtering")
    @GetMapping
    public Page<EncouragementReasonType> getAllWithFilters(
            @RequestParam(required = false) String reasonId,
            @RequestParam(required = false) String typeId,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return service.getAllWithFilters(reasonId, typeId, maxAmount, pageable);
    }

    @Operation(summary = "Get a specific encouragement reason type by ID")
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReasonType> getById(@PathVariable String id) {
        Optional<EncouragementReasonType> result = service.getById(id);
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create or update an encouragement reason type")
    @PostMapping
    public ResponseEntity<EncouragementReasonType> createOrUpdate(@RequestBody EncouragementReasonType encouragementReasonType) {
        EncouragementReasonType saved = service.save(encouragementReasonType);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Delete an encouragement reason type by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
