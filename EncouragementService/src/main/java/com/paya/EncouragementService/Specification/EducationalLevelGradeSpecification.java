package com.paya.EncouragementService.Specification;


import com.paya.EncouragementService.entity.EducationalLevelGrade;
import org.springframework.data.jpa.domain.Specification;

public class EducationalLevelGradeSpecification {

    public static Specification<EducationalLevelGrade> filterByDegree(Integer degree) {
        return (root, query, criteriaBuilder) ->
                degree == null ? null : criteriaBuilder.equal(root.get("educationalLevelGradeDegree"), degree);
    }

    public static Specification<EducationalLevelGrade> filterByGrade(String grade) {
        return (root, query, criteriaBuilder) ->
                grade == null ? null : criteriaBuilder.equal(root.get("educationalLevelGradeGrade"), grade);
    }

    public static Specification<EducationalLevelGrade> filterByStatus(Boolean isActive) {
        return (root, query, criteriaBuilder) ->
                isActive == null ? null : criteriaBuilder.equal(root.get("educationalLevelGradeIsActive"), isActive);
    }
}
