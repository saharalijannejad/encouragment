package com.paya.EncouragementService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_quranic_encouragement")
public class QuranicEncouragement {

    @Id
    @Column(name = "quranic_encouragement_id", length = 32)
    private String quranicEncouragementId;

    @Column(name = "quranic_encouragement_quranic_seniority_id", length = 32)
    private String quranicSeniorityId;

    @Column(name = "quranic_encouragement_registrar_personnel_id", length = 32)
    private String registrarPersonnelId;

    @Column(name = "quranic_encouragement_related_personnel_id", length = 32)
    private String relatedPersonnelId;

    @Column(name = "quranic_encouragement_created_at")
    private LocalDateTime createdAt;

    @Column(name = "quranic_encouragement_amount")
    private Byte amount;

    @Column(name = "quranic_encouragement_updated_at")
    private LocalDateTime updatedAt;
}
