package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.Specification.EncouragementSpecification;
import com.paya.EncouragementService.dto.EncouragementDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.service.EncouragementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/encouragements")
public class EncouragementController {

    @Autowired
    private EncouragementService service;

    @PostMapping("/create")
    public ResponseEntity<Encouragement> createEncouragement(@RequestBody @Valid EncouragementDTO dto) {
        return ResponseEntity.status(201).body(service.createEncouragement(dto));
    }

    @PatchMapping("/update")
    public ResponseEntity<Encouragement> updateEncouragement(@RequestBody @Valid EncouragementDTO dto) {
        return ResponseEntity.ok(service.updateEncouragement(dto));
    }

    @GetMapping
    public ResponseEntity<Page<Encouragement>> filterEncouragements(
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String personnelId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Specification<Encouragement> spec = Specification
                .where(EncouragementSpecification.filterByStatus(status))
                .and(EncouragementSpecification.filterByPersonnel(personnelId))
                .and(EncouragementSpecification.filterByDateRange(startDate, endDate));
        return ResponseEntity.ok(service.filterEncouragements(spec, page, size));
    }
}
