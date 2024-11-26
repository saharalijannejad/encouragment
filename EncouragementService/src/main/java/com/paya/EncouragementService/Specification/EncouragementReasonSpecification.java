package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementReason;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonSpecification {

    public static Specification<EncouragementReason> filterByTitle(String title) {
        return (root, query, criteriaBuilder) ->
                title == null ? null : criteriaBuilder.like(root.get("encouragementReasonTitle"), "%" + title + "%");
    }

    public static Specification<EncouragementReason> filterByStatus(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive == null ? null : criteriaBuilder.equal(root.get("encouragementReasonIsActive"), isActive);
    }
}
