package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.RegistrarPowerLimitsDTO;
import com.paya.EncouragementService.dto.RegistrarPowerLimitsListDTO;
import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.service.RegistrarPowerLimitsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrar-power-limits")
public class RegistrarPowerLimitsController {

    @Autowired
    private RegistrarPowerLimitsService service;

    @PostMapping("/create-list")
    public ResponseEntity<List<RegistrarPowerLimits>> createList(@RequestBody @Valid RegistrarPowerLimitsListDTO listDTO) {
        return ResponseEntity.status(201).body(service.createRegistrarPowerLimits(listDTO.getRegistrarPowerLimits()));
    }

    @PatchMapping("/update-list")
    public ResponseEntity<List<RegistrarPowerLimits>> updateList(@RequestBody @Valid RegistrarPowerLimitsListDTO listDTO) {
        return ResponseEntity.ok(service.updateRegistrarPowerLimits(listDTO.getRegistrarPowerLimits()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrarPowerLimits> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getRegistrarPowerLimitsById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteRegistrarPowerLimits(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<RegistrarPowerLimits>> getAll(
            @RequestParam(required = false) String encouragementTypeId,
            @RequestParam(required = false) String gradeId,
            @RequestParam(required = false) String jobPositionId,
            @RequestParam(required = false) Long maxAmount,
            @RequestParam(required = false) Integer maxDuration,
            @RequestParam(required = false) Integer durationType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<RegistrarPowerLimits> result = service.getRegistrarPowerLimits(encouragementTypeId, gradeId, jobPositionId, maxAmount, maxDuration, durationType, page, size);
        return ResponseEntity.ok(result);
    }
}
