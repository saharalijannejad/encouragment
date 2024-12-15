package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class GradeEncouragementDTO {
    private UUID gradeEncouragementId; // nullable for new records
    private Integer gradeEncouragementNewGrade;
    private UUID gradeEncouragementRegistrarPersonnelId;
    private UUID gradeEncouragementRelatedPersonnelId;
    private java.sql.Date gradeEncouragementCreatedAt;
    private java.sql.Date gradeEncouragementUpdatedAt;
}
