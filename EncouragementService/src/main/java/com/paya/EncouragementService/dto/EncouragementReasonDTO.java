package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementReasonDTO {

    private String encouragementReasonId; // nullable for new records

    @NotNull(message = "Title is required")
    private String encouragementReasonTitle;

    @NotNull(message = "Active status is required")
    private Boolean encouragementReasonIsActive;
}
