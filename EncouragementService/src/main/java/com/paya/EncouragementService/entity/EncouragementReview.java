package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tbl_encouragement_review")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReview {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "encouragement_review_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewId;


    @Column(name = "encouragement_review_encouragement_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewEncouragementId;

    @Column(name = "encouragement_review_registrar_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewRegistrarPersonnelId;


    @Column(name = "encouragement_review_paying_authority_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewPayingAuthorityId;

    @Column(name = "encouragement_review_encouragement_type_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewEncouragementTypeId;

    @Column(name = "encouragement_review_result", nullable = false)
    private Integer encouragementReviewResult;

    @Column(name = "encouragement_review_description", columnDefinition = "nvarchar(max)")
    private String encouragementReviewDescription;

    @Column(name = "encouragement_review_created_at", nullable = false)
    private java.sql.Date encouragementReviewCreatedAt;

    @Column(name = "encouragement_review_amount", precision = 18, scale = 0)
    private Double encouragementReviewAmount;

    @Column(name = "encouragement_review_amount_type")
    private Integer encouragementReviewAmountType;

    @Column(name = "encouragement_review_percentage")
    private Integer encouragementReviewPercentage;

    @Column(name = "encouragement_review_type", nullable = false)
    private Integer encouragementReviewType;

    @Column(name = "encouragement_review_updated_at")
    private java.sql.Date encouragementReviewUpdatedAt;

    // New fields
    @Column(name = "encouragement_review_approval_date")
    private java.sql.Date encouragementReviewApprovalDate;

    @Column(name = "encouragement_review_organization_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReviewOrganizationId;

}
