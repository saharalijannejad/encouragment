package com.paya.EncouragementService.controller;


import com.paya.EncouragementService.dto.RegistrarPowerLimitsDTO;
import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.service.RegistrarPowerLimitsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrar-power-limits")
public class RegistrarPowerLimitsController {

    @Autowired
    private RegistrarPowerLimitsService service;

    @PostMapping("/create")
    public ResponseEntity<RegistrarPowerLimits> createRegistrarPowerLimits(@RequestBody @Valid RegistrarPowerLimitsDTO dto) {
        RegistrarPowerLimits entity = service.createRegistrarPowerLimits(dto);
        return ResponseEntity.status(201).body(entity);
    }

    @PatchMapping("/update")
    public ResponseEntity<RegistrarPowerLimits> updateRegistrarPowerLimits(@RequestBody @Valid RegistrarPowerLimitsDTO dto) {
        RegistrarPowerLimits entity = service.updateRegistrarPowerLimits(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrarPowerLimits> getRegistrarPowerLimitsById(@PathVariable String id) {
        return service.getRegistrarPowerLimitsById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistrarPowerLimits(@PathVariable String id) {
        service.deleteRegistrarPowerLimits(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<RegistrarPowerLimits>> getRegistrarPowerLimits(
            @RequestParam(required = false) String encouragementTypeId,
            @RequestParam(required = false) String gradeId,
            @RequestParam(required = false) String jobPositionId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getRegistrarPowerLimits(encouragementTypeId, gradeId, jobPositionId, page, size));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
