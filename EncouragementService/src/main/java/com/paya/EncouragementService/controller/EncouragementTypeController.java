package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.exception.CustomException;
import com.paya.EncouragementService.service.EncouragementTypeService;
import com.paya.encouragementservice.dto.EncouragementTypeDTO;
import com.paya.encouragementservice.entity.EncouragementType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/encouragement-type")
public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService service;

    // Create
    @PostMapping("/create")
    public ResponseEntity<EncouragementType> createEncouragementType(@RequestBody EncouragementTypeDTO dto) {
        EncouragementType entity = service.createEncouragementType(dto);
        return ResponseEntity.status(201).body(entity);
    }

    // Update
    @PatchMapping("/update")
    public ResponseEntity<EncouragementType> updateEncouragementType(@RequestBody EncouragementTypeDTO dto) {
        EncouragementType entity = service.updateEncouragementType(dto);
        return ResponseEntity.ok(entity);
    }

    // Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> deleteEncouragementType(@PathVariable String id) {
        service.deleteEncouragementType(id);
        return ResponseEntity.ok(Map.of("message", "رکورد با موفقیت حذف شد."));
    }

    // Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementType> getEncouragementTypeById(@PathVariable String id) {
        EncouragementType entity = service.getEncouragementTypeById(id);
        return ResponseEntity.ok(entity);
    }

    // Get All
    @GetMapping("/all")
    public ResponseEntity<List<EncouragementType>> getAllEncouragementTypes() {
        List<EncouragementType> results = service.getAllEncouragementTypes();
        return ResponseEntity.ok(results);
    }

    // Filtering
    @GetMapping("/filter")
    public ResponseEntity<List<EncouragementType>> filterEncouragementTypes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Integer natureType
    ) {
        List<EncouragementType> results = service.filterEncouragementTypes(title, isActive, natureType);
        return ResponseEntity.ok(results);
    }

    // Exception Handler
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Map<String, String>> handleCustomException(CustomException ex) {
        return ResponseEntity.badRequest().body(Map.of("error_code", ex.getCode(), "message", ex.getMessage()));
    }
}
