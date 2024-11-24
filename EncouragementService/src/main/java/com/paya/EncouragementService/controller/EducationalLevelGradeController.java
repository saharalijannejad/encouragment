package com.paya.EncouragementService.controller;


import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.service.EducationalLevelGradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/educational-level-grades")
public class EducationalLevelGradeController {

    @Autowired
    private EducationalLevelGradeService service;

    // دریافت همه رکوردها به صورت صفحه‌بندی شده
    @GetMapping
    public ResponseEntity<Page<EducationalLevelGradeDTO>> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<EducationalLevelGradeDTO> result = service.getAllPaged(page, size);
        return ResponseEntity.ok(result);
    }

    // دریافت رکورد بر اساس ID
    @GetMapping("/{id}")
    public ResponseEntity<EducationalLevelGradeDTO> getById(@PathVariable String id) {
        EducationalLevelGradeDTO dto = service.getById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    // ایجاد یا بروزرسانی رکورد
    @PostMapping
    public ResponseEntity<EducationalLevelGradeDTO> createOrUpdate(@RequestBody EducationalLevelGradeDTO dto) {
        EducationalLevelGradeDTO savedDto = service.createOrUpdate(dto);
        return ResponseEntity.ok(savedDto);
    }

    // حذف رکورد بر اساس ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
