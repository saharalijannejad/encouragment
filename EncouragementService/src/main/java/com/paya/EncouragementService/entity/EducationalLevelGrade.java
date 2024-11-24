package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_educational_level_grade")
@Data
@NoArgsConstructor
public class EducationalLevelGrade {

    @Id
    @Column(name = "educational_level_grade_id", length = 32, nullable = false)
    private String id;

    @Column(name = "educational_level_grade_degree")
    private Byte degree;

    @Column(name = "educational_level_grade_grade", length = 32, nullable = false)
    private String grade;

    @Column(name = "educational_level_grade_status")
    private Boolean status;
}
