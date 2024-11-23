package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "tbl_registrar_power_limits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrarPowerLimit {

    @Id
    @Column(name = "registrar_power_limits_id", nullable = false, length = 32)
    private String registrarPowerLimitsId;

    @Column(name = "registrar_power_limits_encouragement_type_id", nullable = false, length = 32)
    private String registrarPowerLimitsEncouragementTypeId;

    @Column(name = "registrar_power_limits_grade_id", length = 32)
    private String registrarPowerLimitsGradeId;

    @Column(name = "registrar_power_limits_job_position_id", nullable = false, length = 32)
    private String registrarPowerLimitsJobPositionId;

    @Column(name = "registrar_power_limits_max_amount")
    private Long registrarPowerLimitsMaxAmount;

    @Column(name = "registrar_power_limits_max_duration")
    private Byte registrarPowerLimitsMaxDuration;

    @Column(name = "registrar_power_limits_duration_type")
    private Byte registrarPowerLimitsDurationType;
}
