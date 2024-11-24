package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

/**
 * این کلاس مدل داده‌ای جدول tbl_upgrade_degree_seniority است.
 */
@Data
@Entity
@Table(name = "tbl_upgrade_degree_seniority")
public class UpgradeDegreeSeniority {

    @Id
    @Column(name = "upgrade_degree_seniority_id", length = 32, nullable = false)
    private String id = UUID.randomUUID().toString(); // تولید خودکار UUID

    @Column(name = "upgrade_degree_seniority_from_degree", nullable = true)
    private Integer fromDegree; // از مقطع تحصیلی (0/1/2/3/4)

    @Column(name = "upgrade_degree_seniority_to_degree", nullable = true)
    private Integer toDegree; // به مقطع تحصیلی (0/1/2/3/4)

    @Column(name = "upgrade_degree_seniority_status", nullable = true)
    private Boolean isActive; // وضعیت (1=فعال، 0=غیر فعال)

    @Column(name = "upgrade_degree_seniority_max_amount", nullable = true)
    private Integer maxAmount; // حداکثر میزان ارشدیت
}
