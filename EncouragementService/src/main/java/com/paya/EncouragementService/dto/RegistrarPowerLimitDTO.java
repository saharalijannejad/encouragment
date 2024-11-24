package com.paya.EncouragementService.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarPowerLimitDTO {

    private String registrarPowerLimitsId;
    private String registrarPowerLimitsEncouragementTypeId;
    private String registrarPowerLimitsGradeId;
    private String registrarPowerLimitsJobPositionId;
    private Long registrarPowerLimitsMaxAmount;
    private Byte registrarPowerLimitsMaxDuration;
    private Byte registrarPowerLimitsDurationType;
}
