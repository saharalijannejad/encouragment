package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegistrarPowerLimitsDTO {

    private String id; // Nullable for new records

    @NotNull(message = "Encouragement type ID is required")
    private String encouragementTypeId;

    @NotNull(message = "Grade ID is required")
    private String gradeId;

    @NotNull(message = "Job position ID is required")
    private String jobPositionId;

    private Long maxAmount;
    private Integer maxDuration;

    @NotNull(message = "Duration type is required")
    private Integer durationType;
}
