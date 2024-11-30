package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuranicSeniorityDTO {
    private String quranicSeniorityId; // nullable for new records

    @NotNull(message = "Type is required")
    private String quranicSeniorityType;

    @NotNull(message = "Amount is required")
    private String quranicSeniorityAmount;

    @NotNull(message = "Max amount is required")
    private Integer quranicSeniorityMaxAmount;

    @NotNull(message = "Active status is required")
    private Boolean quranicSeniorityIsActive;


}
