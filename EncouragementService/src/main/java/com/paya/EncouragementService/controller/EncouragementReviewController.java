package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReviewDTO;
import com.paya.EncouragementService.entity.EncouragementReview;
import com.paya.EncouragementService.service.EncouragementReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/encouragement-reviews")
public class EncouragementReviewController {

    @Autowired
    private EncouragementReviewService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EncouragementReview createEncouragementReview(@Valid @RequestBody EncouragementReviewDTO dto) {
        return service.createEncouragementReview(dto);
    }

    @PutMapping("/{id}")
    public EncouragementReview updateEncouragementReview(
            @PathVariable String id, @Valid @RequestBody EncouragementReviewDTO dto) {
        dto.setEncouragementReviewId(id);
        return service.updateEncouragementReview(dto);
    }

    @GetMapping("/{id}")
    public Optional<EncouragementReview> getEncouragementReview(@PathVariable String id) {
        return service.getEncouragementReviewById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteEncouragementReview(@PathVariable String id) {
        service.deleteEncouragementReview(id);
    }
}
