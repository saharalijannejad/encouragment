package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegistrarPowerLimitsDTO {

    private UUID id;
    private UUID encouragementTypeId;
    private UUID gradeId;
    private UUID jobPositionId;
    private Long maxAmount;
    private Integer maxDuration;
    private Integer durationType;
}
