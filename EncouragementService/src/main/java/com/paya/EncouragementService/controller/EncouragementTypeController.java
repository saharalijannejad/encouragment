package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/encouragement-type")
public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService service;

    @PostMapping("/create")
    public ResponseEntity<EncouragementType> createEncouragementType(@RequestBody @Valid EncouragementTypeDTO dto) {
        EncouragementType entity = service.createEncouragementType(dto);
        return ResponseEntity.status(201).body(entity);
    }

    @PatchMapping("/update")
    public ResponseEntity<EncouragementType> updateEncouragementType(@RequestBody @Valid EncouragementTypeDTO dto) {
        EncouragementType entity = service.updateEncouragementType(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncouragementType> getEncouragementTypeById(@PathVariable String id) {
        return service.getEncouragementTypeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEncouragementType(@PathVariable String id) {
        service.deleteEncouragementType(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EncouragementType>> getEncouragementTypes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Integer natureType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EncouragementType> result = service.getEncouragementTypes(title, isActive, natureType, page, size);
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
