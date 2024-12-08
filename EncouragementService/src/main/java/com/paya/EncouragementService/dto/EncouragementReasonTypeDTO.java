package com.paya.EncouragementService.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class EncouragementReasonTypeDTO {

    private UUID reasonTypeId;       // encouragement_reason_type_id
    private UUID reasonId;           // encouragement_reason_type_encouragement_reason_id
    private UUID typeId;             // encouragement_reason_type_encouragement_type_id
    private BigDecimal maxAmount;    // encouragement_reason_type_max_amount
    private Integer maxDuration;     // encouragement_reason_type_max_duration
    private String durationType;     // encouragement_reason_type_duration_type

    // سازنده برای ایجاد reasonTypeId به طور خودکار
    public EncouragementReasonTypeDTO() {
        this.reasonTypeId = UUID.randomUUID(); // ایجاد خودکار UUID برای reasonTypeId
    }
}
