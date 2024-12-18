package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.service.RegistrarPowerLimitsService;
import com.paya.EncouragementService.dto.PowerLimitsRequestDTO;
import com.paya.EncouragementService.dto.PowerLimitsResultDTO;
import com.paya.EncouragementService.dto.RegistrarPowerLimitsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/registrar-power-limits")
public class RegistrarPowerLimitsController {

    private final RegistrarPowerLimitsService registrarPowerLimitsService;

    @Autowired
    public RegistrarPowerLimitsController(RegistrarPowerLimitsService registrarPowerLimitsService) {
        this.registrarPowerLimitsService = registrarPowerLimitsService;
    }

    @GetMapping("/get")
    public ResponseEntity<PowerLimitsResultDTO> getRegistrarPowerLimits() {

        UUID defaultGradeId = UUID.randomUUID();
        UUID defaultPositionId = UUID.randomUUID();

        PowerLimitsResultDTO result = registrarPowerLimitsService.getRegistrarPowerLimits(defaultGradeId, defaultPositionId);
        return ResponseEntity.ok(result);
    }


    @PostMapping("/update")
    public ResponseEntity<PowerLimitsResultDTO> updateRegistrarPowerLimits(@RequestBody PowerLimitsRequestDTO requestDTO) {

        PowerLimitsResultDTO updatedResult = registrarPowerLimitsService.updateRegistrarPowerLimits(requestDTO);
        return ResponseEntity.ok(updatedResult);
    }
}
