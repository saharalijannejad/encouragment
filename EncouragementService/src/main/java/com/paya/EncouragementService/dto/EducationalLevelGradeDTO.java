package com.paya.EncouragementService.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EducationalLevelGradeDTO {

    private String educationalLevelGradeId; // nullable for new records

    @NotNull(message = "Degree is required")
    private Integer educationalLevelGradeDegree;

    @NotNull(message = "Grade is required")
    private String educationalLevelGradeGrade;

    @NotNull(message = "Active status is required")
    private Boolean educationalLevelGradeIsActive;
}
