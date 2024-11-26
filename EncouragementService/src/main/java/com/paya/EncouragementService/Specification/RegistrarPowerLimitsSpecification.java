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
}
