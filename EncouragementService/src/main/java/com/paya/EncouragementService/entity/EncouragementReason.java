package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_encouragement_reason")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReason {

    @Id
    @Column(name = "encouragement_reason_id", nullable = false, length = 32)
    private String encouragementReasonId;

    @Column(name = "encouragement_reason_title", nullable = false, length = 50)
    private String encouragementReasonTitle;

    @Column(name = "encouragement_reason_is_active", nullable = false)
    private Boolean encouragementReasonIsActive;
}
