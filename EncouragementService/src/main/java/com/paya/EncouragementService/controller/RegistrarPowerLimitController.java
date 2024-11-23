package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import com.paya.EncouragementService.service.RegistrarPowerLimitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/registrar-power-limits")
public class RegistrarPowerLimitController {

    private final RegistrarPowerLimitService registrarPowerLimitService;

    @Autowired
    public RegistrarPowerLimitController(RegistrarPowerLimitService registrarPowerLimitService) {
        this.registrarPowerLimitService = registrarPowerLimitService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrarPowerLimit> getPowerLimitById(@PathVariable String id) {
        Optional<RegistrarPowerLimit> powerLimit = registrarPowerLimitService.getPowerLimitById(id);
        return powerLimit.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<RegistrarPowerLimit> createOrUpdatePowerLimit(@RequestBody RegistrarPowerLimit registrarPowerLimit) {
        try {
            RegistrarPowerLimit savedPowerLimit = registrarPowerLimitService.createOrUpdatePowerLimit(registrarPowerLimit);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPowerLimit);
        } catch (Exception e) {
            e.printStackTrace();  // چاپ خطا در لاگ‌ها
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePowerLimit(@PathVariable String id) {
        registrarPowerLimitService.deletePowerLimit(id);
        return ResponseEntity.noContent().build();
    }
}
