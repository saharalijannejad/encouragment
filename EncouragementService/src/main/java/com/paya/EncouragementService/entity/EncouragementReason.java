package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "tbl_encouragement_reason")
public class EncouragementReason {

    @Id
    @Column(name = "encouragement_reason_id", length = 32, nullable = false)
    private String id;

    @Column(name = "encouragement_reason_title", length = 50, nullable = false)
    private String title;

    @Column(name = "encouragement_reason_is_active", nullable = false)
    private Boolean isActive;
}