package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.service.QuranicSeniorityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quranic-seniority")
public class QuranicSeniorityController {

    private final QuranicSeniorityService service;

    @Autowired
    public QuranicSeniorityController(QuranicSeniorityService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<QuranicSeniority>> getAllQuranicSeniorities() {
        List<QuranicSeniority> seniorities = service.getAllQuranicSeniorities();
        return ResponseEntity.ok(seniorities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuranicSeniority> getQuranicSeniorityById(@PathVariable String id) {
        return service.getQuranicSeniorityById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<QuranicSeniority> createOrUpdateQuranicSeniority(@RequestBody QuranicSeniority quranicSeniority) {
        QuranicSeniority saved = service.createOrUpdateQuranicSeniority(quranicSeniority);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuranicSeniority(@PathVariable String id) {
        service.deleteQuranicSeniority(id);
        return ResponseEntity.noContent().build();
    }
}
