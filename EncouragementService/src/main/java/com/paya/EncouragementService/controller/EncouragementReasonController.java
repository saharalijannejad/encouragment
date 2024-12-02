package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReasonDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.service.EncouragementReasonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/encouragement-reason")
public class EncouragementReasonController {

    @Autowired
    private EncouragementReasonService service;

    @PostMapping("/create")
    public ResponseEntity<EncouragementReason> createEncouragementReason(@RequestBody @Valid EncouragementReasonDTO dto) {
        EncouragementReason entity = service.createEncouragementReason(dto);
        return ResponseEntity.status(201).body(entity);
    }

    @PatchMapping("/update")
    public ResponseEntity<EncouragementReason> updateEncouragementReason(@RequestBody @Valid EncouragementReasonDTO dto) {
        EncouragementReason entity = service.updateEncouragementReason(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReason> getEncouragementReasonById(@PathVariable String id) {
        return service.getEncouragementReasonById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEncouragementReason(@PathVariable String id) {
        service.deleteEncouragementReason(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EncouragementReason>> getEncouragementReasons(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EncouragementReason> result = service.getEncouragementReasons(title, isActive, page, size);
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
