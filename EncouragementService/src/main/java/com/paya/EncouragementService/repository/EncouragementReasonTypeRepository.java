package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.dto.EncouragementReasonTypeDetailDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EncouragementReasonTypeRepository
        extends JpaRepository<EncouragementReasonType, UUID>, JpaSpecificationExecutor<EncouragementReasonType> {

    boolean existsByEncouragementReasonIdAndEncouragementTypeId(UUID reasonId, UUID typeId);

    boolean existsByEncouragementReasonIdAndEncouragementTypeIdAndEncouragementReasonTypeIdNot(
            UUID reasonId, UUID typeId, UUID reasonTypeId);

    Optional<EncouragementReasonType> findByEncouragementReasonIdAndEncouragementTypeId(UUID reasonId, UUID typeId);

    void deleteByEncouragementReasonIdAndEncouragementTypeId(UUID reasonId, UUID typeId);

    default UUID findEncouragementReasonTypeIdByReasonAndType(UUID reasonId, UUID typeId) {
        return findByEncouragementReasonIdAndEncouragementTypeId(reasonId, typeId)
                .map(EncouragementReasonType::getEncouragementReasonTypeId)
                .orElse(null);
    }

    @Query("""
        SELECT new com.paya.EncouragementService.dto.EncouragementReasonTypeDetailDTO(
            ert.encouragementReasonTypeId,
            ert.encouragementReasonId,
            ert.encouragementTypeId,
            er.encouragementReasonTitle,
            et.encouragementTypeTitle,
            ert.maxAmount,
            ert.maxDuration,
            ert.durationType
        )
        FROM EncouragementReasonType ert
        LEFT JOIN EncouragementReason er ON ert.encouragementReasonId = er.encouragementReasonId
        LEFT JOIN EncouragementType et ON ert.encouragementTypeId = et.encouragementTypeId
        WHERE ert.encouragementReasonTypeId = :reasonTypeId
    """)
    Optional<EncouragementReasonTypeDetailDTO> findReasonTypeDetailsById(@Param("reasonTypeId") UUID reasonTypeId);
}
