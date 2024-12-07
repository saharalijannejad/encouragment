package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/encouragement-types")
@RequiredArgsConstructor
public class EncouragementTypeController {

    private final EncouragementTypeService service;

    @GetMapping
    public Page<EncouragementType> filter(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) Integer natureType,
            Pageable pageable) {
        return service.filter(title, active, natureType, pageable);
    }

    @PostMapping
    public ResponseEntity<EncouragementType> create(@RequestBody EncouragementTypeDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EncouragementType> update(@PathVariable UUID id, @RequestBody EncouragementTypeDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
