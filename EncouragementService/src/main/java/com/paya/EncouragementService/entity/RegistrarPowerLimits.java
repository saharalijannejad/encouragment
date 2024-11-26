package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_registrar_power_limits")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarPowerLimits {

    @Id
    @Column(name = "registrar_power_limits_id", nullable = false, length = 32)
    private String id;

    @Column(name = "registrar_power_limits_encouragement_type_id", nullable = false, length = 32)
    private String encouragementTypeId;

    @Column(name = "registrar_power_limits_grade_id", nullable = false, length = 32)
    private String gradeId;

    @Column(name = "registrar_power_limits_job_position_id", nullable = false, length = 32)
    private String jobPositionId;

    @Column(name = "registrar_power_limits_max_amount")
    private Long maxAmount;

    @Column(name = "registrar_power_limits_max_duration")
    private Integer maxDuration;

    @Column(name = "registrar_power_limits_duration_type")
    private Integer durationType;
}
