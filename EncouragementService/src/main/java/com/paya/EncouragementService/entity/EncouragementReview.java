package com.paya.EncouragementService.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_encouragement_review")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReview {

    @Id
    @Column(name = "encouragement_review_id", nullable = false, length = 32)
    private String id;

    @Column(name = "encouragement_review_encouragement_id", nullable = false, length = 32)
    private String encouragementId;

    @Column(name = "encouragement_review_registrar_personnel_id", nullable = false, length = 32)
    private String registrarPersonnelId;

    @Column(name = "encouragement_review_paying_authority_id", nullable = false, length = 32)
    private String payingAuthorityId;

    @Column(name = "encouragement_review_encouragement_type_id", nullable = false, length = 32)
    private String encouragementTypeId;

    @Column(name = "encouragement_review_result", nullable = false)
    private Integer result;

    @Column(name = "encouragement_review_description")
    private String description;

    @Column(name = "encouragement_review_created_at", nullable = false)
    private String createdAt;

    @Column(name = "encouragement_review_amount")
    private Double amount;

    @Column(name = "encouragement_review_amount_type")
    private Integer amountType;

    @Column(name = "encouragement_review_percentage")
    private Integer percentage;

    @Column(name = "encouragement_review_type")
    private Integer reviewType;

    @Column(name = "encouragement_review_updated_at")
    private String updatedAt;
}
