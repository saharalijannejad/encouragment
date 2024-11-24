package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

public interface RegistrarPowerLimitRepository extends JpaRepository<RegistrarPowerLimit, String>, JpaSpecificationExecutor<RegistrarPowerLimit> {
    // Custom queries can be added here if necessary.
}