package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementDTO {

    private String encouragementId; // Optional for create, required for update

    @NotNull(message = "Related personnel ID is required")
    private String relatedPersonnelId;

    @NotNull(message = "Registrar personnel ID is required")
    private String registrarPersonnelId;

    @NotNull(message = "Approver personnel ID is required")
    private String approverPersonnelId;

    @NotNull(message = "Reason type ID is required")
    private String reasonTypeId;

    private String encouragementNumber; // Auto-generated for create

    private LocalDate createdAt; // Auto-generated for create

    private BigDecimal encouragementAmount;

    private Integer amountType;

    private String description;

    @NotNull(message = "Status is required")
    private Integer status;

    private LocalDate approvedAt;
}
