package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.UUID;

@Data
public class EncouragementTypeDTO {

    private UUID encouragementTypeId; // Mapped from encouragementTypeId

    private String encouragementTypeTitle; // Mapped from encouragementTypeTitle

    private boolean encouragementTypeIsActive; // Mapped from encouragementTypeIsActive

    private int encouragementTypeNatureType; // Mapped from encouragementTypeNatureType


    public EncouragementTypeDTO(UUID encouragementTypeId, String encouragementTypeTitle, boolean encouragementTypeIsActive, int encouragementTypeNatureType) {
        this.encouragementTypeId = encouragementTypeId;
        this.encouragementTypeTitle = encouragementTypeTitle;
        this.encouragementTypeIsActive = encouragementTypeIsActive;
        this.encouragementTypeNatureType = encouragementTypeNatureType;
    }
}
