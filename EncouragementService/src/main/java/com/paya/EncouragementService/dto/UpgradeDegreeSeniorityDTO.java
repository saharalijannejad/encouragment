package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UpgradeDegreeSeniorityDTO {
    private String upgradeDegreeSeniorityId; // Nullable for new records

    @NotNull(message = "From degree is required")
    private Integer upgradeDegreeSeniorityFromDegree;

    @NotNull(message = "To degree is required")
    private Integer upgradeDegreeSeniorityToDegree;

    @NotNull(message = "Active status is required")
    private Boolean upgradeDegreeSeniorityIsActive;

    @NotNull(message = "Max amount is required")
    private Integer upgradeDegreeSeniorityMaxAmount;
}
