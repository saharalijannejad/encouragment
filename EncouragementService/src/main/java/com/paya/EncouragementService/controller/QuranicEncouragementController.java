package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.QuranicEncouragement;
import com.paya.EncouragementService.service.QuranicEncouragementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/quranic-encouragements")
public class QuranicEncouragementController {

    @Autowired
    private QuranicEncouragementService service;

    // Create a new Quranic Encouragement
    @PostMapping
    public ResponseEntity<QuranicEncouragement> create(@RequestBody QuranicEncouragement encouragement) {
        QuranicEncouragement created = service.createOrUpdate(encouragement);
        return ResponseEntity.status(201).body(created); // 201 Created
    }

    // Get a specific Quranic Encouragement by ID
    @GetMapping("/{id}")
    public ResponseEntity<QuranicEncouragement> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok) // 200 OK
                .orElse(ResponseEntity.notFound().build()); // 404 Not Found
    }

    // Update an existing Quranic Encouragement
    @PutMapping("/{id}")
    public ResponseEntity<QuranicEncouragement> update(@PathVariable String id, @RequestBody QuranicEncouragement encouragement) {
        if (!id.equals(encouragement.getQuranicEncouragementId())) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        QuranicEncouragement updated = service.createOrUpdate(encouragement);
        return ResponseEntity.ok(updated); // 200 OK
    }

    // Delete a Quranic Encouragement by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    // Get all Quranic Encouragements with filters and pagination
    @GetMapping
    public ResponseEntity<Page<QuranicEncouragement>> getFilteredEncouragements(
            @RequestParam(required = false) String quranicEncouragementId,
            @RequestParam(required = false) String quranicSeniorityId,
            @RequestParam(required = false) String registrarPersonnelId,
            @RequestParam(required = false) String relatedPersonnelId,
            @RequestParam(required = false) Byte amount,
            @RequestParam(required = false) LocalDateTime createdAt,
            @RequestParam(required = false) LocalDateTime updatedAt,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<QuranicEncouragement> filteredEncouragements = service.getFilteredEncouragements(
                quranicEncouragementId, quranicSeniorityId, registrarPersonnelId, relatedPersonnelId, amount, createdAt, updatedAt, page, size);

        return ResponseEntity.ok(filteredEncouragements); // 200 OK
    }
}
