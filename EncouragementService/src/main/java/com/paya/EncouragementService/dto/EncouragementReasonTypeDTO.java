package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementReasonTypeDTO {

    private String id; // Nullable for new records

    @NotNull(message = "Encouragement reason ID is required")
    private String encouragementReasonId;

    @NotNull(message = "Encouragement type ID is required")
    private String encouragementTypeId;

    private Double maxAmount;
    private Integer maxDuration;

    @NotNull(message = "Duration type is required")
    private Integer durationType;
}
