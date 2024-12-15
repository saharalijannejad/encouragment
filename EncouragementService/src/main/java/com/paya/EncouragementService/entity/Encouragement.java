package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tbl_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Encouragement {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID encouragementId;


    // تغییر به لیست UUID ها
    @ElementCollection
    @CollectionTable(name = "encouragement_related_personnel_ids", joinColumns = @JoinColumn(name = "encouragement_id"))
    @Column(name = "personnel_id", columnDefinition = "uniqueidentifier")
    private List<UUID> encouragementRelatedPersonnelIds;  // تغییر به List<UUID>



    @Column(name = "encouragement_registrar_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementRegistrarPersonnelId;

    @Column(name = "encouragement_approver_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementApproverPersonnelId;

    @Column(name = "encouragement_reason_type_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReasonTypeId;

    @Column(name = "encouragement_number", nullable = false, length = 15)
    private String encouragementNumber;

    @Column(name = "encouragement_created_at", nullable = false)
    private LocalDate encouragementCreatedAt;  // تغییر از String به LocalDate

    @Column(name = "encouragement_amount", nullable = false)
    private Long encouragementAmount;

    @Column(name = "encouragement_amount_type", nullable = false)
    private Integer encouragementAmountType;

    @Column(name = "encouragement_description", nullable = false)
    private String encouragementDescription;

    @Column(name = "encouragement_status", nullable = false)
    private Integer encouragementStatus;

    @Column(name = "encouragement_approved_at")
    private String encouragementApprovedAt;  // باقی می‌ماند String
}
