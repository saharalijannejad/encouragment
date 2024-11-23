package com.paya.EncouragementService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "tbl_encouragement_reason_type")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReasonType {

    @Id
    @Column(name = "encouragement_reason_type_id", nullable = false, length = 32)
    private String encouragementReasonTypeId;

    @Column(name = "encouragement_reason_type_encouragement_reason_id", nullable = false, length = 32)
    private String encouragementReasonTypeEncouragementReasonId;

    @Column(name = "encouragement_reason_type_encouragement_type_id", nullable = false, length = 32)
    private String encouragementReasonTypeEncouragementTypeId;

    @Column(name = "encouragement_reason_type_max_amount")
    private Double encouragementReasonTypeMaxAmount;

    @Column(name = "encouragement_reason_type_max_duration")
    private Integer encouragementReasonTypeMaxDuration;

    @Column(name = "encouragement_reason_type_duration_type")
    private Integer encouragementReasonTypeDurationType;
}
