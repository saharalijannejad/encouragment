package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReasonTypeDTO;
import com.paya.EncouragementService.dto.EncouragementReasonTypeGroupedDTO;
import com.paya.EncouragementService.dto.EncouragementReasonTypeListDTO;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/encouragement-reason-type")
public class EncouragementReasonTypeController {

    @Autowired
    private EncouragementReasonTypeService service;

    @PostMapping("/create-list")
    public ResponseEntity<List<EncouragementReasonType>> createList(@RequestBody @Valid EncouragementReasonTypeListDTO listDTO) {
        return ResponseEntity.status(201).body(service.createEncouragementReasonTypes(listDTO.getEncouragementReasonTypes()));
    }

    @PatchMapping("/update-list")
    public ResponseEntity<List<EncouragementReasonType>> updateList(@RequestBody @Valid EncouragementReasonTypeListDTO listDTO) {
        return ResponseEntity.ok(service.updateEncouragementReasonTypes(listDTO.getEncouragementReasonTypes()));
    }

    @GetMapping("/grouped")
    public ResponseEntity<List<EncouragementReasonTypeGroupedDTO>> getGrouped(
            @RequestParam(required = false) String reasonId,
            @RequestParam(required = false) String typeId,
            @RequestParam(required = false) Integer durationType) {
        return ResponseEntity.ok(service.getGroupedEncouragementReasonTypes(reasonId, typeId, durationType));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncouragementReasonType> getById(@PathVariable String id) {
        return service.getEncouragementReasonTypeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteEncouragementReasonType(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EncouragementReasonType>> getAll(
            @RequestParam(required = false) String reasonId,
            @RequestParam(required = false) String typeId,
            @RequestParam(required = false) Integer durationType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getEncouragementReasonTypes(reasonId, typeId, durationType, page, size));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
