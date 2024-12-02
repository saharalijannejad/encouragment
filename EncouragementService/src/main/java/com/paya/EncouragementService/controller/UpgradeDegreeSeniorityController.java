package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.UpgradeDegreeSeniorityDTO;
import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import com.paya.EncouragementService.service.UpgradeDegreeSeniorityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/upgrade-degree-seniority")
public class UpgradeDegreeSeniorityController {

    @Autowired
    private UpgradeDegreeSeniorityService service;

    @PostMapping("/create")
    public ResponseEntity<UpgradeDegreeSeniority> createUpgradeDegreeSeniority(@RequestBody @Valid UpgradeDegreeSeniorityDTO dto) {
        UpgradeDegreeSeniority entity = service.createUpgradeDegreeSeniority(dto);
        return ResponseEntity.status(201).body(entity);
    }

    @PatchMapping("/update")
    public ResponseEntity<UpgradeDegreeSeniority> updateUpgradeDegreeSeniority(@RequestBody @Valid UpgradeDegreeSeniorityDTO dto) {
        UpgradeDegreeSeniority entity = service.updateUpgradeDegreeSeniority(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UpgradeDegreeSeniority> getUpgradeDegreeSeniorityById(@PathVariable String id) {
        return service.getUpgradeDegreeSeniorityById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUpgradeDegreeSeniority(@PathVariable String id) {
        service.deleteUpgradeDegreeSeniority(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<UpgradeDegreeSeniority>> getUpgradeDegreeSeniorities(
            @RequestParam(required = false) Integer fromDegree,
            @RequestParam(required = false) Integer toDegree,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Integer maxAmount,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getUpgradeDegreeSeniorities(fromDegree, toDegree, isActive, maxAmount, page, size));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
