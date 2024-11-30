package com.paya.EncouragementService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tbl_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Encouragement {

    @Id
    @Column(name = "encouragement_id", nullable = false, length = 32)
    private String encouragementId;

    @Column(name = "encouragement_related_personnel_id", nullable = false, length = 32)
    private String relatedPersonnelId;

    @Column(name = "encouragement_registrar_personnel_id", nullable = false, length = 32)
    private String registrarPersonnelId;

    @Column(name = "encouragement_approver_personnel_id", nullable = false, length = 32)
    private String approverPersonnelId;

    @Column(name = "encouragement_reason_type_id", nullable = false, length = 32)
    private String reasonTypeId;

    @Column(name = "encouragement_number", nullable = false, length = 15, unique = true)
    private String encouragementNumber;

    @Column(name = "encouragement_created_at", nullable = false)
    private LocalDate createdAt;

    @Column(name = "encouragement_amount", precision = 18, scale = 0)
    private BigDecimal encouragementAmount;

    @Column(name = "encouragement_amount_type")
    private Integer amountType;

    @Column(name = "encouragement_description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "encouragement_status", nullable = false)
    private Integer status;

    @Column(name = "encouragement_approved_at")
    private LocalDate approvedAt;
}
