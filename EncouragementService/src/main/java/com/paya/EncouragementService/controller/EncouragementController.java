package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.*;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.service.EncouragementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/encouragements")
@RequiredArgsConstructor
public class EncouragementController {

    private final EncouragementService encouragementService;

    // GET Method: List All Encouragements
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllEncouragements(
            @RequestParam(required = false) List<UUID> relatedPersonnelIds,
            @RequestParam(required = false) UUID registrarPersonnelId) {

        // دریافت تمام تشویق‌ها از سرویس
        List<EncouragementDTO> encouragements = encouragementService.getAllEncouragements(relatedPersonnelIds, registrarPersonnelId);

        // ساختن پاسخ برای ارسال
        Map<String, Object> response = Map.of("encouragements", encouragements);

        // ارسال پاسخ به همراه وضعیت 200 (OK)
        return ResponseEntity.ok(response);
    }


    // POST Method: Create New Encouragement

    @PostMapping
    public ResponseEntity<Map<String, Object>> createEncouragement(@RequestBody EncouragementCreateRequestSpecial request) {
        // ایجاد تشویق‌ها برای پرسنل‌های مختلف
        encouragementService.createEncouragement(request);

        // ساخت پاسخ با لیستی از شناسه‌ها
        Map<String, Object> response = new HashMap<>();
        response.put("status", "Created successfully");

        // شناسه‌های تشویق‌های ایجاد شده
        List<UUID> encouragementIds = new ArrayList<>();
        for (UUID personnelId : request.getEncouragementRelatedPersonnelIds()) {
            encouragementIds.add(UUID.randomUUID());  // اضافه کردن شناسه‌های جدید برای هر پرسنل
        }

        response.put("encouragementIds", encouragementIds);

        // بازگشت پاسخ با وضعیت CREATED
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PatchMapping("/{id}")
    public ResponseEntity<Encouragement> updateEncouragement(
            @PathVariable UUID id,
            @RequestBody EncouragementCreateRequestSpecial request) {
        Encouragement updatedEncouragement = encouragementService.updateEncouragement(id, request);
        return ResponseEntity.ok(updatedEncouragement);
    }

    // DELETE Method: Delete Encouragement by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEncouragement(@PathVariable UUID id) {
        encouragementService.deleteEncouragement(id);

        Map<String, String> response = new HashMap<>();
        response.put("status", "Deleted successfully");

        return ResponseEntity.ok(response);
    }
}
