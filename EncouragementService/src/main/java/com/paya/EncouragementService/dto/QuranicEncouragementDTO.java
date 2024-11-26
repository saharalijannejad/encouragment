package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuranicEncouragementDTO {

    private String quranicEncouragementId; // nullable for new records

    @NotNull(message = "Quranic seniority ID is required")
    private String quranicSeniorityId;

    @NotNull(message = "Registrar personnel ID is required")
    private String registrarPersonnelId;

    @NotNull(message = "Related personnel ID is required")
    private String relatedPersonnelId;

    private java.sql.Date createdAt;

    private Integer amount;

    private java.sql.Date updatedAt;
}
