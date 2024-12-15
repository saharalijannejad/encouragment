package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tbl_quranic_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuranicEncouragement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "quranic_encouragement_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID quranicEncouragementId;

    @Column(name = "quranic_encouragement_quranic_seniority_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID quranicSeniorityId;

    @Column(name = "quranic_encouragement_registrar_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID registrarPersonnelId;

    @Column(name = "quranic_encouragement_related_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID relatedPersonnelId;

    @Column(name = "quranic_encouragement_created_at")
    private java.sql.Date createdAt;

    @Column(name = "quranic_encouragement_amount")
    private Integer amount;

    @Column(name = "quranic_encouragement_updated_at")
    private java.sql.Date updatedAt;
}
