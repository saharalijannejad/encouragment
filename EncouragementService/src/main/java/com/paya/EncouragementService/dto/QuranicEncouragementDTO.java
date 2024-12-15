package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuranicEncouragementDTO {

    private UUID quranicEncouragementId; // nullable for new records
    private UUID quranicSeniorityId;
    private UUID registrarPersonnelId;
    private UUID relatedPersonnelId;
    private java.sql.Date createdAt;
    private Integer amount;
    private java.sql.Date updatedAt;
}
