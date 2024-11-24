package com.paya.EncouragementService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Encouragement Reason Type Data Transfer Object")
public class EncouragementReasonTypeDTO {

    @Schema(description = "ID of the Encouragement Reason Type", example = "123456")
    private String encouragementReasonTypeId;

    @Schema(description = "Encouragement Reason ID", example = "789123")
    private String encouragementReasonTypeEncouragementReasonId;

    @Schema(description = "Encouragement Type ID", example = "456789")
    private String encouragementReasonTypeEncouragementTypeId;

    @Schema(description = "Maximum amount for this type", example = "5000.0")
    private Double encouragementReasonTypeMaxAmount;

    @Schema(description = "Maximum duration for this type", example = "30")
    private Integer encouragementReasonTypeMaxDuration;

    @Schema(description = "Type of duration (e.g., hours, days, etc.)", example = "1")
    private Integer encouragementReasonTypeDurationType;
}
