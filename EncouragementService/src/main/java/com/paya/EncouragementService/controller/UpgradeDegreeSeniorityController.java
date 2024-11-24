package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import com.paya.EncouragementService.service.UpgradeDegreeSeniorityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * کنترلر برای عملیات CRUD ارشدیت
 */
@RestController
@RequestMapping("/api/upgrade-degree-seniority")
public class UpgradeDegreeSeniorityController {

    @Autowired
    private UpgradeDegreeSeniorityService service;

    /**
     * دریافت همه رکوردها
     */
    @GetMapping
    public ResponseEntity<List<UpgradeDegreeSeniority>> getAll() {
        List<UpgradeDegreeSeniority> records = service.getAll();
        return ResponseEntity.ok(records);
    }

    /**
     * دریافت یک رکورد بر اساس ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<UpgradeDegreeSeniority> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * ایجاد یا بروزرسانی رکورد
     */
    @PostMapping
    public ResponseEntity<UpgradeDegreeSeniority> createOrUpdate(@RequestBody UpgradeDegreeSeniority seniority) {
        UpgradeDegreeSeniority saved = service.createOrUpdate(seniority);
        return ResponseEntity.ok(saved);
    }

    /**
     * حذف رکورد بر اساس ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
