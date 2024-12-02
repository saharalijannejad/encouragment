package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import org.springframework.data.jpa.domain.Specification;

public class RegistrarPowerLimitsSpecification {

    public static Specification<RegistrarPowerLimits> filterByEncouragementTypeId(String encouragementTypeId) {
        return (root, query, criteriaBuilder) ->
                encouragementTypeId == null ? null : criteriaBuilder.equal(root.get("encouragementTypeId"), encouragementTypeId);
    }

    public static Specification<RegistrarPowerLimits> filterByGradeId(String gradeId) {
        return (root, query, criteriaBuilder) ->
                gradeId == null ? null : criteriaBuilder.equal(root.get("gradeId"), gradeId);
    }

    public static Specification<RegistrarPowerLimits> filterByJobPositionId(String jobPositionId) {
        return (root, query, criteriaBuilder) ->
                jobPositionId == null ? null : criteriaBuilder.equal(root.get("jobPositionId"), jobPositionId);
    }

    public static Specification<RegistrarPowerLimits> filterByMaxAmount(Long maxAmount) {
        return (root, query, criteriaBuilder) ->
                maxAmount == null ? null : criteriaBuilder.equal(root.get("maxAmount"), maxAmount);
    }

    public static Specification<RegistrarPowerLimits> filterByMaxDuration(Integer maxDuration) {
        return (root, query, criteriaBuilder) ->
                maxDuration == null ? null : criteriaBuilder.equal(root.get("maxDuration"), maxDuration);
    }

    public static Specification<RegistrarPowerLimits> filterByDurationType(Integer durationType) {
        return (root, query, criteriaBuilder) ->
                durationType == null ? null : criteriaBuilder.equal(root.get("durationType"), durationType);
    }
}
