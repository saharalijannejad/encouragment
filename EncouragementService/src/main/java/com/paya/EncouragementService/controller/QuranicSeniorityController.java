package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.QuranicSeniorityDTO;
import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.service.QuranicSeniorityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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


    @PostMapping("/create")
    public ResponseEntity<QuranicSeniority> createQuranicSeniority(@RequestBody @Valid QuranicSeniorityDTO dto) {
        QuranicSeniority entity = service.createQuranicSeniority(dto);
        return ResponseEntity.status(201).body(entity);
    }

    @PatchMapping("/update")
    public ResponseEntity<QuranicSeniority> updateQuranicSeniority(@RequestBody @Valid QuranicSeniorityDTO dto) {
        QuranicSeniority entity = service.updateQuranicSeniority(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuranicSeniority> getQuranicSeniorityById(@PathVariable String id) {
        return service.getQuranicSeniorityById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuranicSeniority(@PathVariable String id) {
        service.deleteQuranicSeniority(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<QuranicSeniority>> getQuranicSeniorities(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String amount,
            @RequestParam(required = false) Integer maxAmount,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<QuranicSeniority> result = service.getQuranicSeniorities(type, amount, maxAmount,isActive, page, size);
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
