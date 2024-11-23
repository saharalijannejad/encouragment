package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrarPowerLimitRepository extends JpaRepository<RegistrarPowerLimit, String> {
    // You can add custom queries here if needed
}
