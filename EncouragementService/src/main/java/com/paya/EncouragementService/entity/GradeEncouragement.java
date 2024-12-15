package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tbl_grade_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeEncouragement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "grade_encouragement_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID gradeEncouragementId;

    @Column(name = "grade_encouragement_new_grade", nullable = false)
    private Integer gradeEncouragementNewGrade;

    @Column(name = "grade_encouragement_registrar_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID gradeEncouragementRegistrarPersonnelId;


    @Column(name = "grade_encouragement_related_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID gradeEncouragementRelatedPersonnelId;

    @Column(name = "grade_encouragement_created_at", nullable = false)
    private java.sql.Date gradeEncouragementCreatedAt;

    @Column(name = "grade_encouragement_updated_at", nullable = false)
    private java.sql.Date gradeEncouragementUpdatedAt;
}
