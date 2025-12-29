package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tbl_registrar_power_limits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrarPowerLimits {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "registrar_power_limits_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID id;

    @Column(name = "registrar_power_limits_encouragement_type_id", nullable = false,columnDefinition = "uniqueidentifier")
    private UUID encouragementTypeId;

    @Column(name = "registrar_power_limits_grade_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID gradeId;

    @Column(name = "registrar_power_limits_job_position_id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID jobPositionId;

    @Column(name = "registrar_power_limits_max_amount")
    private Long maxAmount;

    @Column(name = "registrar_power_limits_max_duration")
    private Integer maxDuration;

    @Column(name = "registrar_power_limits_duration_type")
    private Integer durationType;
}
