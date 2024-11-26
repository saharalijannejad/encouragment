package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RegistrarPowerLimitsRepository
        extends JpaRepository<RegistrarPowerLimits, String>, JpaSpecificationExecutor<RegistrarPowerLimits> {
}