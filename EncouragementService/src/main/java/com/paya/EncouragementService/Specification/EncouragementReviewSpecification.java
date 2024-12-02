package com.paya.EncouragementService.specification;

import com.paya.EncouragementService.entity.EncouragementReview;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReviewSpecification {

    public static Specification<EncouragementReview> filterByResult(Integer result) {
        return (root, query, criteriaBuilder) ->
                result == null ? null : criteriaBuilder.equal(root.get("result"), result);
    }

    public static Specification<EncouragementReview> filterByReviewType(Integer reviewType) {
        return (root, query, criteriaBuilder) ->
                reviewType == null ? null : criteriaBuilder.equal(root.get("reviewType"), reviewType);
    }

    public static Specification<EncouragementReview> filterByRegistrar(String registrarId) {
        return (root, query, criteriaBuilder) ->
                registrarId == null ? null : criteriaBuilder.equal(root.get("registrarPersonnelId"), registrarId);
    }
}
