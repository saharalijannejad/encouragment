package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EducationalLevelGrade;
import com.paya.EncouragementService.entity.QuranicSeniority;
import org.springframework.data.jpa.domain.Specification;

public class QuranicSenioritySpecification {

    public static Specification<QuranicSeniority> filterByType(String type) {
        return (root, query, criteriaBuilder) ->
                type == null ? null : criteriaBuilder.like(root.get("quranicSeniorityType"), "%" + type + "%");
    }

    public static Specification<QuranicSeniority> filterByAmount(String amount) {
        return (root, query, criteriaBuilder) ->
                amount == null ? null : criteriaBuilder.like(root.get("quranicSeniorityAmount"), "%" + amount + "%");
    }

    public static Specification<QuranicSeniority> filterByMaxAmount(Integer maxAmount) {
        return (root, query, criteriaBuilder) ->
                maxAmount == null ? null : criteriaBuilder.equal(root.get("quranicSeniorityMaxAmount"), maxAmount);
    }

    public static Specification<QuranicSeniority> filterByStatus(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive == null ? null : criteriaBuilder.equal(root.get("quranicSeniorityGradeIsActive"), isActive);
    }
}
