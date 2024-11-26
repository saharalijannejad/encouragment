package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_quranic_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuranicEncouragement {

    @Id
    @Column(name = "quranic_encouragement_id", nullable = false, length = 32)
    private String quranicEncouragementId;

    @Column(name = "quranic_encouragement_quranic_seniority_id", nullable = false, length = 32)
    private String quranicSeniorityId;

    @Column(name = "quranic_encouragement_registrar_personnel_id", nullable = false, length = 32)
    private String registrarPersonnelId;

    @Column(name = "quranic_encouragement_related_personnel_id", nullable = false, length = 32)
    private String relatedPersonnelId;

    @Column(name = "quranic_encouragement_created_at")
    private java.sql.Date createdAt;

    @Column(name = "quranic_encouragement_amount")
    private Integer amount;

    @Column(name = "quranic_encouragement_updated_at")
    private java.sql.Date updatedAt;
}
