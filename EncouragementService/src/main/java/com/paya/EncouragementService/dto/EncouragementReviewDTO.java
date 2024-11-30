package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementReviewDTO {
    private String id; // nullable for new records

    @NotNull(message = "Encouragement ID is required")
    private String encouragementId;

    @NotNull(message = "Registrar Personnel ID is required")
    private String registrarPersonnelId;

    @NotNull(message = "Paying Authority ID is required")
    private String payingAuthorityId;

    @NotNull(message = "Encouragement Type ID is required")
    private String encouragementTypeId;

    @NotNull(message = "Result is required")
    private Integer result;

    private String description;
    private String createdAt;
    private Double amount;
    private Integer amountType;
    private Integer percentage;
    private Integer reviewType;
    private String updatedAt;
}
