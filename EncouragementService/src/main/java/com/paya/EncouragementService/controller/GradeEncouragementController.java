package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.GradeEncouragementDTO;
import com.paya.EncouragementService.entity.GradeEncouragement;
import com.paya.EncouragementService.service.GradeEncouragementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.UUID;

@RestController
@RequestMapping("/api/grade-encouragements")
public class GradeEncouragementController {

    @Autowired
    private GradeEncouragementService service;

    // ایجاد GradeEncouragement جدید
    @PostMapping
    public GradeEncouragement createGradeEncouragement(@RequestBody @Valid GradeEncouragementDTO dto) {
        return service.createGradeEncouragement(dto);
    }

    // به‌روزرسانی GradeEncouragement موجود
    @PatchMapping
    public GradeEncouragement updateGradeEncouragement(@RequestBody @Valid GradeEncouragementDTO dto) {
        return service.updateGradeEncouragement(dto);
    }

    // دریافت GradeEncouragement با شناسه مشخص
    @GetMapping("/{id}")
    public GradeEncouragement getGradeEncouragement(@PathVariable UUID id) {
        return service.getGradeEncouragementById(id)
                .orElseThrow(() -> new IllegalArgumentException("GradeEncouragement not found"));
    }

    // دریافت لیستی از GradeEncouragementها با فیلتر و صفحه‌بندی
    @GetMapping
    public Page<GradeEncouragement> getGradeEncouragements(
            @RequestParam(value = "newGrade", required = false) Integer newGrade,
            @RequestParam(value = "registrarPersonnelId", required = false) String registrarPersonnelId,
            @RequestParam(value = "relatedPersonnelId", required = false) String relatedPersonnelId,
            @RequestParam(value = "createdAt", required = false) Date createdAt,
            @RequestParam(value = "updatedAt", required = false) Date updatedAt,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return service.getGradeEncouragements(newGrade, registrarPersonnelId, relatedPersonnelId, createdAt, updatedAt, page, size);
    }

    // حذف GradeEncouragement با شناسه مشخص
    @DeleteMapping("/{id}")
    public void deleteGradeEncouragement(@PathVariable UUID id) {
        service.deleteGradeEncouragement(id);
    }

    // مدیریت خطاهای IllegalArgumentException
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
