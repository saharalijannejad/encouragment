package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.Encouragement;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class EncouragementSpecification {

    public static Specification<Encouragement> filterByStatus(Integer status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Encouragement> filterByPersonnel(String personnelId) {
        return (root, query, criteriaBuilder) ->
                personnelId == null ? null : criteriaBuilder.or(
                        criteriaBuilder.equal(root.get("relatedPersonnelId"), personnelId),
                        criteriaBuilder.equal(root.get("registrarPersonnelId"), personnelId),
                        criteriaBuilder.equal(root.get("approverPersonnelId"), personnelId)
                );
    }

    public static Specification<Encouragement> filterByDateRange(LocalDate start, LocalDate end) {
        return (root, query, criteriaBuilder) -> {
            if (start == null && end == null) return null;
            if (start != null && end != null) {
                return criteriaBuilder.between(root.get("createdAt"), start, end);
            }
            if (start != null) {
                return criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), start);
            }
            return criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), end);
        };
    }
}
