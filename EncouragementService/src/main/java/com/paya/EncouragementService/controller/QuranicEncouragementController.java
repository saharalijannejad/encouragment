package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.QuranicEncouragementDTO;
import com.paya.EncouragementService.entity.QuranicEncouragement;
import com.paya.EncouragementService.service.QuranicEncouragementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/quranic-encouragement")
public class QuranicEncouragementController {

    @Autowired
    private QuranicEncouragementService service;


    @PostMapping
    public QuranicEncouragement createQuranicEncouragement(@Valid @RequestBody QuranicEncouragementDTO dto) {
        return service.createQuranicEncouragement(dto);
    }

    @PatchMapping("/update")
    public QuranicEncouragement updateQuranicEncouragement(@Valid @RequestBody QuranicEncouragementDTO dto) {
        return service.updateQuranicEncouragement(dto);
    }

    @GetMapping("/{id}")
    public QuranicEncouragement getQuranicEncouragementById(@PathVariable UUID id) {
        return service.getQuranicEncouragementById(id)
                .orElseThrow(() -> new IllegalArgumentException("Quranic Encouragement not found"));
    }


    @DeleteMapping("/{id}")
    public void deleteQuranicEncouragement(@PathVariable UUID id) {
        service.deleteQuranicEncouragement(id);
    }

    @GetMapping
    public Page<QuranicEncouragement> getQuranicEncouragements(
            @RequestParam(required = false) String seniorityId,
            @RequestParam(required = false) String registrarId,
            @RequestParam(required = false) String relatedPersonnelId,
            @RequestParam(required = false) Integer amount,
            @RequestParam(required = false) java.sql.Date createdAt,
            @RequestParam int page,
            @RequestParam int size) {
        return service.getQuranicEncouragements(seniorityId, registrarId, relatedPersonnelId, amount, createdAt, page, size);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
