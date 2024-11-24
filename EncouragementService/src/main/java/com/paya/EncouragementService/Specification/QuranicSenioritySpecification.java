package com.paya.EncouragementService.specification;

import com.paya.EncouragementService.entity.QuranicSeniority;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class QuranicSenioritySpecification {

    public static Specification<QuranicSeniority> getFilterSpecification(
            String quranicSeniorityId,
            String quranicSeniorityType,
            String quranicSeniorityAmount,
            Byte quranicSeniorityMaxAmount
    ) {
        return (root, query, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction();

            if (StringUtils.hasText(quranicSeniorityId)) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(root.get("quranicSeniorityId"), quranicSeniorityId)
                );
            }

            if (StringUtils.hasText(quranicSeniorityType)) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.like(root.get("quranicSeniorityType"), "%" + quranicSeniorityType + "%")
                );
            }

            if (StringUtils.hasText(quranicSeniorityAmount)) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.like(root.get("quranicSeniorityAmount"), "%" + quranicSeniorityAmount + "%")
                );
            }

            if (quranicSeniorityMaxAmount != null) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(root.get("quranicSeniorityMaxAmount"), quranicSeniorityMaxAmount)
                );
            }

            return predicate;
        };
    }
}
