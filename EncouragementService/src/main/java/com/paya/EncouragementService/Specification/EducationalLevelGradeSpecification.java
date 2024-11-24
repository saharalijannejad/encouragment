package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EducationalLevelGrade;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class EducationalLevelGradeSpecification {

    public static Specification<EducationalLevelGrade> getFilterSpecification(String id, Byte degree, String grade, Boolean status) {
        return (root, query, criteriaBuilder) -> {
            // Filters for the ID
            if (StringUtils.hasText(id)) {
                query.where(criteriaBuilder.equal(root.get("id"), id));
            }
            // Filters for the degree
            if (degree != null) {
                query.where(criteriaBuilder.equal(root.get("degree"), degree));
            }
            // Filters for the grade
            if (StringUtils.hasText(grade)) {
                query.where(criteriaBuilder.like(root.get("grade"), "%" + grade + "%"));
            }
            // Filters for the status
            if (status != null) {
                query.where(criteriaBuilder.equal(root.get("status"), status));
            }

            return query.getRestriction();
        };
    }
}
