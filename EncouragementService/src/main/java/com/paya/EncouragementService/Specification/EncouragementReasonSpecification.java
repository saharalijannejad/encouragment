package com.paya.EncouragementService.Specification;


import com.paya.EncouragementService.entity.EncouragementReason;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonSpecification {

    public static Specification<EncouragementReason> hasTitle(String title) {
        return (root, query, criteriaBuilder) ->
                title != null ? criteriaBuilder.like(root.get("title"), "%" + title + "%") : null;
    }

    public static Specification<EncouragementReason> isActive(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive != null ? criteriaBuilder.equal(root.get("isActive"), isActive) : null;
    }
}
