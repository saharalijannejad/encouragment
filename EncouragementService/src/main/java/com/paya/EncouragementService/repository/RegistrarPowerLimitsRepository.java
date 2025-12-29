package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistrarPowerLimitsRepository extends JpaRepository<RegistrarPowerLimits, UUID> ,JpaSpecificationExecutor<RegistrarPowerLimits> {

    void deleteByEncouragementTypeId(UUID encouragementTypeId);

    // متد برای جستجو بر اساس gradeId
    List<RegistrarPowerLimits> findByGradeId(UUID gradeId);

    // متد برای جستجو بر اساس positionId
    List<RegistrarPowerLimits> findByJobPositionId(UUID positionId);

    // متد برای جستجو بر اساس هر دو
    List<RegistrarPowerLimits> findByGradeIdAndJobPositionId(UUID gradeId, UUID jobPositionId);

}