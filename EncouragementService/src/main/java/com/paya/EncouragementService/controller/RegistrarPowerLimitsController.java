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

    /**
     * متد GET برای دریافت power limits بر اساس gradeId و positionId
     * @param gradeId شناسه grade
     * @param positionId شناسه position
     * @return داده‌ها به صورت PowerLimitsResultDTO
     */
    @GetMapping("/get/{gradeId}/{positionId}")
    public ResponseEntity<PowerLimitsResultDTO> getRegistrarPowerLimits(
            @PathVariable UUID gradeId,
            @PathVariable UUID positionId) {

        PowerLimitsResultDTO result = registrarPowerLimitsService.getRegistrarPowerLimits(gradeId, positionId);
        return ResponseEntity.ok(result);
    }

    /**
     * متد POST برای به روز رسانی یا اضافه کردن power types
     * @param requestDTO اطلاعات ورودی برای update و delete
     * @return نتیجه به روز رسانی شده به صورت PowerLimitsResultDTO
     */
    @PostMapping("/update")
    public ResponseEntity<PowerLimitsResultDTO> updateRegistrarPowerLimits(@RequestBody PowerLimitsRequestDTO requestDTO) {

        PowerLimitsResultDTO updatedResult = registrarPowerLimitsService.updateRegistrarPowerLimits(requestDTO);
        return ResponseEntity.ok(updatedResult);
    }
}
