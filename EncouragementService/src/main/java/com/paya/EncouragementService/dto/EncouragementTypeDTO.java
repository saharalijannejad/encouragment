package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementTypeDTO {
    private String encouragementTypeId; // nullable for new records

    @NotNull(message = "Title is required")
    private String encouragementTypeTitle;

    @NotNull(message = "Active status is required")
    private Boolean encouragementTypeIsActive;

    @NotNull(message = "Nature type is required")
    private Integer encouragementTypeNatureType;
}