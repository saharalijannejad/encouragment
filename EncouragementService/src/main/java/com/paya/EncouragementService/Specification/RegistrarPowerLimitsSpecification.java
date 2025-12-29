package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.service.EncouragementTypeService;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

public class RegistrarPowerLimitsSpecification {

    @Autowired
    private static EncouragementTypeService encouragementTypeService;

    public static Specification<RegistrarPowerLimits> filterByEncouragementTypeId(String typeTitle) {
        return (root, query, criteriaBuilder) -> {
            if (typeTitle == null) {
                return null;
            }
            UUID encouragementTypeId = encouragementTypeService.getEncouragementTypeIdByTitle(typeTitle);
            if (encouragementTypeId == null) {
                return null; // اگر نوع تشویق پیدا نشد هیچ داده‌ای برنگردانیم
            }
            return criteriaBuilder.equal(root.get("encouragementTypeId"), encouragementTypeId);
        };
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
