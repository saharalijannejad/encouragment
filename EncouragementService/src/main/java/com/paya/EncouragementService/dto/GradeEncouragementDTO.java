package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class GradeEncouragementDTO {
    private String gradeEncouragementId; // nullable for new records

    @NotNull(message = "New grade is required")
    private Integer gradeEncouragementNewGrade;

    @NotNull(message = "Registrar personnel ID is required")
    private String gradeEncouragementRegistrarPersonnelId;

    @NotNull(message = "Related personnel ID is required")
    private String gradeEncouragementRelatedPersonnelId;

    @NotNull(message = "Created at date is required")
    private java.sql.Date gradeEncouragementCreatedAt;

    @NotNull(message = "Updated at date is required")
    private java.sql.Date gradeEncouragementUpdatedAt;
}
