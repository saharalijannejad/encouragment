package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_encouragement_reason_type")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReasonType {

    @Id
    @Column(name = "encouragement_reason_type_id", nullable = false, length = 32)
    private String id;

    @Column(name = "encouragement_reason_type_encouragement_reason_id", nullable = false, length = 32)
    private String encouragementReasonId;

    @Column(name = "encouragement_reason_type_encouragement_type_id", nullable = false, length = 32)
    private String encouragementTypeId;

    @Column(name = "encouragement_reason_type_max_amount")
    private Double maxAmount;

    @Column(name = "encouragement_reason_type_max_duration")
    private Integer maxDuration;

    @Column(name = "encouragement_reason_type_duration_type")
    private Integer durationType;
}
