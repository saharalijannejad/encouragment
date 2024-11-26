package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_educational_level_grade")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EducationalLevelGrade {

    @Id
    @Column(name = "educational_level_grade_id", nullable = false, length = 32)
    private String educationalLevelGradeId;

    @Column(name = "educational_level_grade_degree", nullable = false)
    private Integer educationalLevelGradeDegree;

    @Column(name = "educational_level_grade_grade", nullable = false, length = 32)
    private String educationalLevelGradeGrade;

    @Column(name = "educational_level_grade_is_active", nullable = false)
    private Boolean educationalLevelGradeIsActive;
}
