package com.paya.EncouragementService.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class EducationalLevelGradeDTO {

    private UUID educationalLevelGradeId; // nullable for new records
    private Integer educationalLevelGradeDegree;
    private UUID educationalLevelGradeGradeId;
    private Boolean educationalLevelGradeIsActive;
}
