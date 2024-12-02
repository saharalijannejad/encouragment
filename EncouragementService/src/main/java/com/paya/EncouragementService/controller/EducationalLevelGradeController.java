package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.entity.EducationalLevelGrade;
import com.paya.EncouragementService.service.EducationalLevelGradeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/educational-level-grade")
public class EducationalLevelGradeController {

    @Autowired
    private EducationalLevelGradeService service;

    @PostMapping("/create")
    public ResponseEntity<EducationalLevelGrade> createEducationalLevelGrade(@RequestBody @Valid EducationalLevelGradeDTO dto) {
        try {
            EducationalLevelGrade entity = service.createEducationalLevelGrade(dto);
            return ResponseEntity.status(201).body(entity);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(null); // Conflict برای مقادیر تکراری
        }
    }

    @PatchMapping("/update")
    public ResponseEntity<EducationalLevelGrade> updateEducationalLevelGrade(@RequestBody @Valid EducationalLevelGradeDTO dto) {
        try {
            EducationalLevelGrade entity = service.updateEducationalLevelGrade(dto);
            return ResponseEntity.ok(entity);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(null); // Conflict برای مقادیر تکراری
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EducationalLevelGrade> getEducationalLevelGradeById(@PathVariable String id) {
        return service.getEducationalLevelGradeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEducationalLevelGrade(@PathVariable String id) {
        service.deleteEducationalLevelGrade(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EducationalLevelGrade>> getEducationalLevelGrades(
            @RequestParam(required = false) Integer degree,
            @RequestParam(required = false) String grade,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EducationalLevelGrade> result = service.getEducationalLevelGrades(degree, grade, isActive, page, size);
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
