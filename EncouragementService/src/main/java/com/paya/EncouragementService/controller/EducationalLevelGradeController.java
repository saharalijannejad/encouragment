package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.entity.EducationalLevelGrade;
import com.paya.EncouragementService.service.EducationalLevelGradeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.UUID;

@RestController
@RequestMapping("/api/educational-level-grade")
public class EducationalLevelGradeController {

    @Autowired
    private EducationalLevelGradeService service;

    // Create
    @PostMapping("/create")
    public ResponseEntity<EducationalLevelGrade> createEducationalLevelGrade(@RequestBody @Valid EducationalLevelGradeDTO dto) {
        try {
            // متد ایجاد از سرویس فراخوانی می‌شود که مسئولیت ایجاد شناسه و ذخیره را دارد
            EducationalLevelGrade entity = service.createEducationalLevelGrade(dto);
            return ResponseEntity.status(201).body(entity); // بازگشت با کد 201 برای ایجاد موفق
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(null); // در صورتی که خطا در هنگام ایجاد رخ دهد، کد 409 بازگشت داده می‌شود
        }
    }

    // Update
    @PatchMapping("/update")
    public ResponseEntity<EducationalLevelGrade> updateEducationalLevelGrade(@RequestBody @Valid EducationalLevelGradeDTO dto) {
        try {
            // فراخوانی متد آپدیت از سرویس
            EducationalLevelGrade entity = service.updateEducationalLevelGrade(dto);
            return ResponseEntity.ok(entity); // بازگشت رکورد به‌روز شده با کد 200
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(null); // در صورتی که خطا در آپدیت رخ دهد، کد 409 بازگشت داده می‌شود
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
        // تبدیل شناسه از نوع String به UUID
        UUID uuid = UUID.fromString(id);

        // فراخوانی متد حذف از سرویس
        service.deleteEducationalLevelGrade(uuid);

        return ResponseEntity.noContent().build(); // بازگشت پاسخ 204 (بدون محتوا) به‌صورت موفق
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
