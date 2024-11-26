package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegistrarPowerLimitsDTO {
    private String id; // nullable for create

    @NotNull(message = "Encouragement Type ID is required")
    private String encouragementTypeId;

    @NotNull(message = "Grade ID is required")
    private String gradeId;

    @NotNull(message = "Job Position ID is required")
    private String jobPositionId;

    private Long maxAmount;
    private Integer maxDuration;
    private Integer durationType;
}
