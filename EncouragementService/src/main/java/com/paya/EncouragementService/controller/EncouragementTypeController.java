package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-types")
@Tag(name = "Encouragement Type Controller", description = "CRUD and filtering APIs for Encouragement Type")
public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService service;

    @Operation(summary = "Get all encouragement types with optional filters and pagination")
    @GetMapping
    public Page<EncouragementType> getAll(Pageable pageable,
                                          @RequestParam(required = false) String title,
                                          @RequestParam(required = false) Boolean isActive,
                                          @RequestParam(required = false) Byte natureType) {
        return service.getAll(pageable, title, isActive, natureType);
    }

    @Operation(summary = "Get an encouragement type by ID")
    @GetMapping("/{id}")
    public EncouragementType getById(@PathVariable String id) {
        return service.getById(id).orElseThrow(() -> new RuntimeException("Encouragement Type not found"));
    }

    @Operation(summary = "Create a new encouragement type")
    @PostMapping
    public EncouragementType create(@RequestBody EncouragementTypeDTO dto) {
        return service.create(dto);
    }

    @Operation(summary = "Update an existing encouragement type")
    @PatchMapping("/{id}")
    public EncouragementType update(@PathVariable String id, @RequestBody EncouragementTypeDTO dto) {
        return service.update(id, dto);
    }

    @Operation(summary = "Delete an encouragement type by ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
