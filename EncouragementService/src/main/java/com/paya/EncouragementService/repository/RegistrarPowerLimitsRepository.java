package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistrarPowerLimitsRepository extends JpaRepository<RegistrarPowerLimits, UUID> {
    List<RegistrarPowerLimits> findByGradeIdAndJobPositionId(UUID gradeId, UUID jobPositionId);

    // متد برای حذف رکوردها بر اساس encouragementTypeId
    void deleteByEncouragementTypeId(UUID encouragementTypeId);
}