package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.UpgradeDegreeSeniorityDTO;
import com.paya.EncouragementService.service.UpgradeDegreeSeniorityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/upgrade-degree-seniority")
public class UpgradeDegreeSeniorityController {

    private final UpgradeDegreeSeniorityService service;

    @Autowired
    public UpgradeDegreeSeniorityController(UpgradeDegreeSeniorityService service) {
        this.service = service;
    }

    // Create or Update
    @PostMapping
    public ResponseEntity<UpgradeDegreeSeniorityDTO> createOrUpdate(@Valid @RequestBody UpgradeDegreeSeniorityDTO dto) {
        UpgradeDegreeSeniorityDTO savedDTO = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDTO);
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<UpgradeDegreeSeniorityDTO> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // Get all with filters and pagination
    @GetMapping
    public ResponseEntity<Page<UpgradeDegreeSeniorityDTO>> getAllWithFilters(
            UpgradeDegreeSeniorityDTO filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<UpgradeDegreeSeniorityDTO> result = service.getAllWithFilters(filters, pageable);

        return ResponseEntity.ok(result);
    }
}
