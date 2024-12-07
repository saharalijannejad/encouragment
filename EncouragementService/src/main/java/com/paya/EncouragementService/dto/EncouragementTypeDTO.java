package com.paya.EncouragementService.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class EncouragementTypeDTO {

    private UUID id; // Mapped from encouragementTypeId

    private String title; // Mapped from encouragementTypeTitle

    private boolean active; // Mapped from encouragementTypeIsActive

    private int natureType; // Mapped from encouragementTypeNatureType
}
