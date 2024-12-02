package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReviewDTO;
import com.paya.EncouragementService.entity.EncouragementReview;
import com.paya.EncouragementService.service.EncouragementReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-review")
public class EncouragementReviewController {

    @Autowired
    private EncouragementReviewService service;

    @PostMapping("/create")
    public ResponseEntity<EncouragementReview> createReview(@RequestBody @Valid EncouragementReviewDTO dto) {
        EncouragementReview review = service.createReview(dto);
        return ResponseEntity.status(201).body(review);
    }

    @PatchMapping("/update")
    public ResponseEntity<EncouragementReview> updateReview(@RequestBody @Valid EncouragementReviewDTO dto) {
        EncouragementReview review = service.updateReview(dto);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReview> getReviewById(@PathVariable String id) {
        return service.getReviewById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable String id) {
        service.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<EncouragementReview>> searchReviews(
            @RequestParam(required = false) String registrarId,
            @RequestParam(required = false) Integer result,
            @RequestParam(required = false) String date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.filterReviews(registrarId, result, date, page, size));
    }
}
