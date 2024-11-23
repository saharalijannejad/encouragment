package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/encouragement-reason-types")
public class EncouragementReasonTypeController {

    private final EncouragementReasonTypeService service;

    @Autowired
    public EncouragementReasonTypeController(EncouragementReasonTypeService service) {
        this.service = service;
    }

    // گرفتن همه موارد
    @GetMapping
    public List<EncouragementReasonType> getAll() {
        return service.getAll();
    }

    // گرفتن یک مورد خاص بر اساس ID
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReasonType> getById(@PathVariable String id) {
        Optional<EncouragementReasonType> result = service.getById(id);
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ذخیره یا آپدیت یک مورد
    @PostMapping
    public ResponseEntity<EncouragementReasonType> createOrUpdate(@RequestBody EncouragementReasonType encouragementReasonType) {
        EncouragementReasonType saved = service.save(encouragementReasonType);
        System.out.println("Received: " + encouragementReasonType);
        return ResponseEntity.ok(saved);
    }



    // حذف یک مورد
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
