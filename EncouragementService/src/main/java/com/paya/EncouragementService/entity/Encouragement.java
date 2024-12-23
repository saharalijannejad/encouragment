package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Entity
@Table(name = "tbl_encouragement")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Encouragement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID encouragementId;


/*    @ElementCollection
    @CollectionTable(name = "encouragement_related_personnel_ids", joinColumns = @JoinColumn(name = "encouragement_id"))
    @Column(name = "personnel_id", columnDefinition = "uniqueidentifier")
    private List<UUID> encouragementRelatedPersonnelIds;*/

    @Column(name = "encouragement_related_personnel_id", nullable = false)
    private UUID encouragementRelatedPersonnelId;

    @Column(name = "encouragement_registrar_personnel_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementRegistrarPersonnelId;

    @Column(name = "encouragement_approver_personnel_id", columnDefinition = "uniqueidentifier")
    private UUID encouragementApproverPersonnelId;

    @Column(name = "encouragement_reason_type_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID encouragementReasonTypeId;

    @Column(name = "encouragement_number", nullable = false, length = 15)
    private String encouragementNumber;

    @PrePersist
    private void generateEncouragementNumber() {
        if (this.encouragementNumber == null) {
            this.encouragementNumber = String.format("%015d", new Random().nextInt(1000000000));
        }
    }

    @Column(name = "encouragement_created_at")
    private LocalDate encouragementCreatedAt;  // تغییر از String به LocalDate

    @Column(name = "encouragement_amount", nullable = false)
    private Long encouragementAmount;

    @Column(name = "encouragement_amount_type")
    private Integer encouragementAmountType;

    @Column(name = "encouragement_description")
    private String encouragementDescription;

    @Column(name = "encouragement_status")
    private Integer encouragementStatus;

    @Column(name = "encouragement_approved_at")
    private String encouragementApprovedAt;
}
