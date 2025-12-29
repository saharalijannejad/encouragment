package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarPowerLimitsDetailDTO {

    private UUID registrarPowerLimitsId;
    private UUID encouragementTypeId;
    private String gradeId;
    private String jobPositionId;
    private String encouragementTypeTitle;  // عنوان نوع تشویق
    private String gradeTitle;              // عنوان درجه
    private String jobPositionTitle;        // عنوان شغل
    private BigDecimal maxAmount;
    private Integer maxDuration;
    private Integer durationType;  // tinyint
}