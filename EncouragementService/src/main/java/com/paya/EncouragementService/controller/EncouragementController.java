package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.service.EncouragementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/encouragements")
public class EncouragementController {

    @Autowired
    private EncouragementService encouragementService;

    // Create a new Encouragement
    @PostMapping
    public ResponseEntity<Encouragement> createEncouragement(@Valid @RequestBody EncouragementDTO encouragementDTO) {
        Encouragement encouragement = encouragementService.createEncouragement(encouragementDTO);
        return new ResponseEntity<>(encouragement, HttpStatus.CREATED);
    }

    // Update an existing Encouragement
    @PutMapping("/{id}")
    public ResponseEntity<Encouragement> updateEncouragement(@PathVariable("id") String encouragementId, @Valid @RequestBody EncouragementDTO encouragementDTO) {
        Encouragement updatedEncouragement = encouragementService.updateEncouragement(encouragementId, encouragementDTO);
        return updatedEncouragement != null ? ResponseEntity.ok(updatedEncouragement) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    // Get all Encouragements with filters and pagination
    @GetMapping
    public ResponseEntity<Page<Encouragement>> getEncouragements(
            @RequestParam(value = "relatedPersonnelIds", required = false) List<String> relatedPersonnelIds,
            @RequestParam(value = "status", required = false) Integer status,
            @RequestParam(value = "registrarPersonnelId", required = false) String registrarPersonnelId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Page<Encouragement> encouragements = encouragementService.getAllEncouragements(relatedPersonnelIds, status, registrarPersonnelId, page, size);
        return new ResponseEntity<>(encouragements, HttpStatus.OK);
    }

    // Get Encouragement by ID
    @GetMapping("/{id}")
    public ResponseEntity<Encouragement> getEncouragementById(@PathVariable("id") String encouragementId) {
        Optional<Encouragement> encouragement = encouragementService.getEncouragementById(encouragementId);
        return encouragement.isPresent() ? ResponseEntity.ok(encouragement.get()) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    // Delete an Encouragement by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEncouragement(@PathVariable("id") String encouragementId) {
        encouragementService.deleteEncouragement(encouragementId);
        return ResponseEntity.noContent().build();
    }
}
