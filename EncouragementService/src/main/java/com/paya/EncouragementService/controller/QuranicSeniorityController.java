package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.QuranicSeniorityDTO;
import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.service.QuranicSeniorityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/quranic-seniority")
public class QuranicSeniorityController {

    @Autowired
    private QuranicSeniorityService service;

    // متد برای دریافت مقدار حداکثر ارشدیت
    @GetMapping("/max-seniority")
    public ResponseEntity<Integer> getMaxSeniority() {
        int maxSeniority = service.getMaxSeniority();
        return ResponseEntity.ok(maxSeniority);
    }

    // متد برای بروزرسانی مقدار حداکثر ارشدیت
    @PatchMapping("/max-seniority")
    public ResponseEntity<Void> updateMaxSeniority(@RequestParam int newMaxSeniority) {
        service.updateMaxSeniority(newMaxSeniority);
        return ResponseEntity.noContent().build();
    }

    // متد برای ایجاد یک ارشدیت جدید
    @PostMapping("/create")
    public ResponseEntity<QuranicSeniority> createQuranicSeniority(@RequestBody @Valid QuranicSeniorityDTO dto) {
        QuranicSeniority entity = service.createQuranicSeniority(dto);
        return ResponseEntity.status(201).body(entity);
    }

    // متد برای بروزرسانی ارشدیت موجود
    @PatchMapping("/update")
    public ResponseEntity<QuranicSeniority> updateQuranicSeniority(@RequestBody @Valid QuranicSeniorityDTO dto) {
        QuranicSeniority entity = service.updateQuranicSeniority(dto);
        return ResponseEntity.ok(entity);
    }

    // متد برای دریافت ارشدیت براساس شناسه
    @GetMapping("/{id}")
    public ResponseEntity<QuranicSeniority> getQuranicSeniorityById(@PathVariable String id) {
        try {
            UUID quranicSeniorityId = UUID.fromString(id); // تبدیل شناسه به UUID
            return service.getQuranicSeniorityById(quranicSeniorityId)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // در صورت نادرست بودن فرمت UUID
        }
    }

    // متد برای حذف ارشدیت براساس شناسه

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuranicSeniority(@PathVariable String id) {
        try {
            UUID quranicSeniorityId = UUID.fromString(id); // تبدیل شناسه به UUID
            service.deleteQuranicSeniority(quranicSeniorityId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); // در صورت نادرست بودن فرمت UUID
        }
    }

    // متد برای دریافت لیست ارشدیت‌ها با فیلترها و صفحه‌بندی
    @GetMapping
    public ResponseEntity<Page<QuranicSeniority>> getQuranicSeniorities(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String amount,
            @RequestParam(required = false) Integer maxAmount,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<QuranicSeniority> result = service.getQuranicSeniorities(type, amount, maxAmount, isActive, page, size);
        return ResponseEntity.ok(result);
    }

    // هندل کردن خطاها برای IllegalArgumentException
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
