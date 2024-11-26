package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonTypeSpecification {

    public static Specification<EncouragementReasonType> filterByEncouragementReasonId(String reasonId) {
        return (root, query, criteriaBuilder) ->
                reasonId == null ? null : criteriaBuilder.equal(root.get("encouragementReasonId"), reasonId);
    }

    public static Specification<EncouragementReasonType> filterByEncouragementTypeId(String typeId) {
        return (root, query, criteriaBuilder) ->
                typeId == null ? null : criteriaBuilder.equal(root.get("encouragementTypeId"), typeId);
    }

    public static Specification<EncouragementReasonType> filterByDurationType(Integer durationType) {
        return (root, query, criteriaBuilder) ->
                durationType == null ? null : criteriaBuilder.equal(root.get("durationType"), durationType);
    }
}
