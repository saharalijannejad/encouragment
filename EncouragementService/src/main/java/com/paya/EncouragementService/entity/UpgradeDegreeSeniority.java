package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_upgrade_degree_seniority")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpgradeDegreeSeniority {

    @Id
    @Column(name = "upgrade_degree_seniority_id", nullable = false, length = 32)
    private String upgradeDegreeSeniorityId;

    @Column(name = "upgrade_degree_seniority_from_degree", nullable = false)
    private Integer upgradeDegreeSeniorityFromDegree;

    @Column(name = "upgrade_degree_seniority_to_degree", nullable = false)
    private Integer upgradeDegreeSeniorityToDegree;

    @Column(name = "upgrade_degree_seniority_is_active", nullable = false)
    private Boolean upgradeDegreeSeniorityIsActive;

    @Column(name = "upgrade_degree_seniority_max_amount", nullable = false)
    private Integer upgradeDegreeSeniorityMaxAmount;
}
