package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_quranic_seniority")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuranicSeniority {

    @Id
    @Column(name = "quranic_seniority_id", nullable = false, length = 32)
    private String quranicSeniorityId;

    @Column(name = "quranic_seniority_type", nullable = false, length = 50)
    private String quranicSeniorityType;

    @Column(name = "quranic_seniority_amount", nullable = false, length = 50)
    private String quranicSeniorityAmount;

    @Column(name = "quranic_seniority_max_amount", nullable = false)
    private Integer quranicSeniorityMaxAmount;

    @Column(name = "quranic_seniority_is_active", nullable = false)
    private Boolean quranicSeniorityIsActive = true; // مقدار پیش‌فرض
}
