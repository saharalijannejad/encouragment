package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import org.springframework.data.jpa.domain.Specification;

public class RegistrarPowerLimitSpecification {

    public static Specification<RegistrarPowerLimit> hasRegistrarPowerLimitsId(String id) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("registrarPowerLimitsId"), "%" + id + "%");
    }

    public static Specification<RegistrarPowerLimit> hasEncouragementTypeId(String typeId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("registrarPowerLimitsEncouragementTypeId"), "%" + typeId + "%");
    }

    public static Specification<RegistrarPowerLimit> hasGradeId(String gradeId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("registrarPowerLimitsGradeId"), "%" + gradeId + "%");
    }

    public static Specification<RegistrarPowerLimit> hasJobPositionId(String jobPositionId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("registrarPowerLimitsJobPositionId"), "%" + jobPositionId + "%");
    }

    public static Specification<RegistrarPowerLimit> hasMaxAmount(Long maxAmount) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("registrarPowerLimitsMaxAmount"), maxAmount);
    }

    public static Specification<RegistrarPowerLimit> hasMaxDuration(Byte maxDuration) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("registrarPowerLimitsMaxDuration"), maxDuration);
    }

    public static Specification<RegistrarPowerLimit> hasDurationType(Byte durationType) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("registrarPowerLimitsDurationType"), durationType);
    }

    // Combined specification to filter by any non-null parameters
    public static Specification<RegistrarPowerLimit> getFilterSpecification(
            String registrarPowerLimitsId,
            String registrarPowerLimitsEncouragementTypeId,
            String registrarPowerLimitsGradeId,
            String registrarPowerLimitsJobPositionId,
            Long registrarPowerLimitsMaxAmount,
            Byte registrarPowerLimitsMaxDuration,
            Byte registrarPowerLimitsDurationType) {

        Specification<RegistrarPowerLimit> spec = Specification.where(null);

        if (registrarPowerLimitsId != null) {
            spec = spec.and(hasRegistrarPowerLimitsId(registrarPowerLimitsId));
        }
        if (registrarPowerLimitsEncouragementTypeId != null) {
            spec = spec.and(hasEncouragementTypeId(registrarPowerLimitsEncouragementTypeId));
        }
        if (registrarPowerLimitsGradeId != null) {
            spec = spec.and(hasGradeId(registrarPowerLimitsGradeId));
        }
        if (registrarPowerLimitsJobPositionId != null) {
            spec = spec.and(hasJobPositionId(registrarPowerLimitsJobPositionId));
        }
        if (registrarPowerLimitsMaxAmount != null) {
            spec = spec.and(hasMaxAmount(registrarPowerLimitsMaxAmount));
        }
        if (registrarPowerLimitsMaxDuration != null) {
            spec = spec.and(hasMaxDuration(registrarPowerLimitsMaxDuration));
        }
        if (registrarPowerLimitsDurationType != null) {
            spec = spec.and(hasDurationType(registrarPowerLimitsDurationType));
        }

        return spec;
    }
}
