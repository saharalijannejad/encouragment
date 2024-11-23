package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_quranic_seniority")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuranicSeniority {

    @Id
    @Column(name = "quranic_seniority_id", nullable = false, length = 32)
    private String quranicSeniorityId;

    @Column(name = "quranic_seniority_type", length = 50)
    private String quranicSeniorityType;

    @Column(name = "quranic_seniority_amount", length = 50)
    private String quranicSeniorityAmount;

    @Column(name = "quranic_seniority_max_amount")
    private Byte quranicSeniorityMaxAmount;
}
