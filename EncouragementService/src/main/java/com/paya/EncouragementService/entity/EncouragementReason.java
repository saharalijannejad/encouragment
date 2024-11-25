package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_encouragement_reason")
public class EncouragementReason {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String encouragementReasonId;

    @Column(nullable = false, length = 50)
    private String encouragementReasonTitle;

    @Column(nullable = false)
    private boolean encouragementReasonIsActive;
}
