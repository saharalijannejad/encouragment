package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.service.QuranicSeniorityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/quranic-seniority")
public class QuranicSeniorityController {

    private final QuranicSeniorityService service;

    @Autowired
    public QuranicSeniorityController(QuranicSeniorityService service) {
        this.service = service;
    }

    // Create or Update Quranic Seniority
    @PostMapping
    public ResponseEntity<QuranicSeniority> createOrUpdateQuranicSeniority(@RequestBody QuranicSeniority quranicSeniority) {
        QuranicSeniority saved = service.createOrUpdateQuranicSeniority(quranicSeniority);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get All Quranic Seniorities with filters and pagination
    @GetMapping
    public ResponseEntity<Page<QuranicSeniority>> getQuranicSenioritiesWithFilters(
            @RequestParam(required = false) String quranicSeniorityId,
            @RequestParam(required = false) String quranicSeniorityType,
            @RequestParam(required = false) String quranicSeniorityAmount,
            @RequestParam(required = false) Byte quranicSeniorityMaxAmount,
            Pageable pageable) {

        Page<QuranicSeniority> seniorities = service.getQuranicSenioritiesWithFilters(
                quranicSeniorityId,
                quranicSeniorityType,
                quranicSeniorityAmount,
                quranicSeniorityMaxAmount,
                pageable
        );
        return ResponseEntity.ok(seniorities);
    }

    // Get Quranic Seniority by ID
    @GetMapping("/{id}")
    public ResponseEntity<QuranicSeniority> getQuranicSeniorityById(@PathVariable String id) {
        Optional<QuranicSeniority> quranicSeniority = service.getQuranicSeniorityById(id);
        return quranicSeniority.map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Delete Quranic Seniority by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuranicSeniority(@PathVariable String id) {
        service.deleteQuranicSeniority(id);
        return ResponseEntity.noContent().build();
    }
}
