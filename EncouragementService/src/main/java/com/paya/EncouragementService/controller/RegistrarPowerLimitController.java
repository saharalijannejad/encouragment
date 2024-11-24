package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import com.paya.EncouragementService.service.RegistrarPowerLimitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrar-power-limits")
public class RegistrarPowerLimitController {

    private final RegistrarPowerLimitService registrarPowerLimitService;

    @Autowired
    public RegistrarPowerLimitController(RegistrarPowerLimitService registrarPowerLimitService) {
        this.registrarPowerLimitService = registrarPowerLimitService;
    }

    @Operation(summary = "Get a registrar power limit by ID")
    @GetMapping("/{id}")
    public ResponseEntity<RegistrarPowerLimit> getPowerLimitById(@PathVariable String id) {
        return registrarPowerLimitService.getPowerLimitById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @Operation(summary = "Create or update a registrar power limit")
    @PostMapping
    public ResponseEntity<RegistrarPowerLimit> createOrUpdatePowerLimit(@RequestBody RegistrarPowerLimit registrarPowerLimit) {
        try {
            RegistrarPowerLimit savedPowerLimit = registrarPowerLimitService.createOrUpdatePowerLimit(registrarPowerLimit);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPowerLimit);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @Operation(summary = "Delete a registrar power limit")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePowerLimit(@PathVariable String id) {
        registrarPowerLimitService.deletePowerLimit(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get registrar power limits with dynamic filters and pagination")
    @GetMapping
    public ResponseEntity<Page<RegistrarPowerLimit>> getPowerLimitsWithFilters(
            @RequestParam(required = false) String registrarPowerLimitsId,
            @RequestParam(required = false) String registrarPowerLimitsEncouragementTypeId,
            @RequestParam(required = false) String registrarPowerLimitsGradeId,
            @RequestParam(required = false) String registrarPowerLimitsJobPositionId,
            @RequestParam(required = false) Long registrarPowerLimitsMaxAmount,
            @RequestParam(required = false) Byte registrarPowerLimitsMaxDuration,
            @RequestParam(required = false) Byte registrarPowerLimitsDurationType,
            @Parameter(description = "Page number and size for pagination") Pageable pageable) {

        Page<RegistrarPowerLimit> powerLimits = registrarPowerLimitService.getPowerLimitsWithFilters(
                registrarPowerLimitsId,
                registrarPowerLimitsEncouragementTypeId,
                registrarPowerLimitsGradeId,
                registrarPowerLimitsJobPositionId,
                registrarPowerLimitsMaxAmount,
                registrarPowerLimitsMaxDuration,
                registrarPowerLimitsDurationType,
                pageable
        );

        return ResponseEntity.ok(powerLimits);
    }
}
