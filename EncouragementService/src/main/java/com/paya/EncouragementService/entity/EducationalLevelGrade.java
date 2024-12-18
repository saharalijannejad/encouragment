package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tbl_educational_level_grade")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationalLevelGrade {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "educational_level_grade_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID educationalLevelGradeId;

    @Column(name = "educational_level_grade_degree", nullable = false)
    private Integer educationalLevelGradeDegree;

    @Column(name = "educational_level_grade_grade_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID educationalLevelGradeGradeId;


    @Column(name = "educational_level_grade_is_active", nullable = false)
    private Boolean educationalLevelGradeIsActive;
}
