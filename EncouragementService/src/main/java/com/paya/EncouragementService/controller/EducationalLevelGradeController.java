package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.service.EducationalLevelGradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/educational-level-grades")
public class EducationalLevelGradeController {

    @Autowired
    private EducationalLevelGradeService service;

    // Get all records with filters and pagination
    @GetMapping
    public ResponseEntity<Page<EducationalLevelGradeDTO>> getAllPaged(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) Byte degree,
            @RequestParam(required = false) String grade,
            @RequestParam(required = false) Boolean status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EducationalLevelGradeDTO> result = service.getAllPagedWithFilters(id, degree, grade, status, page, size);
        return ResponseEntity.ok(result);
    }

    // Get a record by ID
    @GetMapping("/{id}")
    public ResponseEntity<EducationalLevelGradeDTO> getById(@PathVariable String id) {
        EducationalLevelGradeDTO dto = service.getById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    // Create or update a record
    @PostMapping
    public ResponseEntity<EducationalLevelGradeDTO> createOrUpdate(@RequestBody EducationalLevelGradeDTO dto) {
        EducationalLevelGradeDTO savedDto = service.createOrUpdate(dto);
        return ResponseEntity.ok(savedDto);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
