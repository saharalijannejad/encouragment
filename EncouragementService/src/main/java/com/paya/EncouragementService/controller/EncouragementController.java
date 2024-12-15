package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementCreateRequestSpecial;
import com.paya.EncouragementService.dto.EncouragementSpecialDTO;
import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.dto.EncouragementTypeSpecialDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.service.EncouragementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/encouragements")
@RequiredArgsConstructor
public class EncouragementController {

    private final EncouragementService encouragementService;

    // GET Method: List All Encouragements
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllEncouragements() {
        List<EncouragementSpecialDTO> encouragements = encouragementService.getAllEncouragements();
        Map<String, Object> response = new HashMap<>();
        response.put("personnels", encouragements.stream()
                .map(EncouragementSpecialDTO::getPersonnels)
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList()));

        if (!encouragements.isEmpty()) {
            // تغییر نوع از EncouragementTypeDTO به EncouragementTypeSpecialDTO
            EncouragementTypeSpecialDTO typeInfo = encouragements.get(0).getType();
            response.put("type", typeInfo);
        }

        return ResponseEntity.ok(response);
    }

    // POST Method: Create New Encouragement
    @PostMapping
    public ResponseEntity<Map<String, Object>> createEncouragement(@RequestBody EncouragementCreateRequestSpecial request) {
        Encouragement encouragement = encouragementService.createEncouragement(request);

        Map<String, Object> response = new HashMap<>();
        response.put("encouragementId", encouragement.getEncouragementId());
        response.put("status", "Created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // PUT Method: Update Existing Encouragement
    @PatchMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateEncouragement(
            @PathVariable UUID id,
            @RequestBody EncouragementCreateRequestSpecial request) {
        Encouragement updatedEncouragement = encouragementService.updateEncouragement(id, request);

        Map<String, Object> response = new HashMap<>();
        response.put("encouragementId", updatedEncouragement.getEncouragementId());
        response.put("status", "Updated successfully");

        return ResponseEntity.ok(response);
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
