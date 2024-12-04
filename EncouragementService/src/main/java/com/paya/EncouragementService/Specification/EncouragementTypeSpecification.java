package com.paya.EncouragementService.Specification;

import com.paya.encouragementservice.entity.EncouragementType;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementTypeSpecification {

    public static Specification<EncouragementType> hasTitle(String title) {
        return (root, query, criteriaBuilder) ->
                title == null ? null : criteriaBuilder.equal(root.get("encouragementTypeTitle"), title);
    }

    public static Specification<EncouragementType> isActive(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive == null ? null : criteriaBuilder.equal(root.get("encouragementTypeIsActive"), isActive);
    }

    public static Specification<EncouragementType> hasNatureType(Integer natureType) {
        return (root, query, criteriaBuilder) ->
                natureType == null ? null : criteriaBuilder.equal(root.get("encouragementTypeNatureType"), natureType);
    }
}
