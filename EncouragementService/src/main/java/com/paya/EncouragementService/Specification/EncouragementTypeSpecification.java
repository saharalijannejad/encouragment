package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.domain.Specification;


public class EncouragementTypeSpecification {

    public static Specification<EncouragementType> filterByTitle(String title) {
        return (root, query, criteriaBuilder) ->
                title == null ? null : criteriaBuilder.like(root.get("encouragementTypeTitle"), "%" + title + "%");
    }

    public static Specification<EncouragementType> filterByStatus(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive == null ? null : criteriaBuilder.equal(root.get("encouragementTypeIsActive"), isActive);
    }

    public static Specification<EncouragementType> filterByNatureType(Integer natureType) {
        return (root, query, criteriaBuilder) ->
                natureType == null ? null : criteriaBuilder.equal(root.get("encouragementTypeNatureType"), natureType);
    }
}
