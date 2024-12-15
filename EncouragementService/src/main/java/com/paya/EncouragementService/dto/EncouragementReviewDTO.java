package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementReviewDTO {

    private UUID encouragementReviewId; // nullable for new records

    @NotNull(message = "Encouragement ID is required")
    private UUID encouragementReviewEncouragementId;

    @NotNull(message = "Registrar Personnel ID is required")
    private UUID encouragementReviewRegistrarPersonnelId;

    @NotNull(message = "Paying Authority ID is required")
    private UUID encouragementReviewPayingAuthorityId;

    @NotNull(message = "Encouragement Type ID is required")
    private UUID encouragementReviewEncouragementTypeId;

    @NotNull(message = "Review Result is required")
    private Integer encouragementReviewResult;

    private String encouragementReviewDescription;

    @NotNull(message = "Created At is required")
    private java.sql.Date encouragementReviewCreatedAt;

    private Double encouragementReviewAmount;

    private Integer encouragementReviewAmountType;

    private Integer encouragementReviewPercentage;

    @NotNull(message = "Review Type is required")
    private Integer encouragementReviewType;

    private java.sql.Date encouragementReviewUpdatedAt;

    private java.sql.Date encouragementReviewApprovalDate;

    private String encouragementReviewOrganizationId;
}
