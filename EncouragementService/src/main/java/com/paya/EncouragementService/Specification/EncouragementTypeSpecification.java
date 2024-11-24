package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementTypeSpecification {

    public static Specification<EncouragementType> hasTitle(String title) {
        return (root, query, criteriaBuilder) -> title == null ? null :
                criteriaBuilder.like(root.get("title"), "%" + title + "%");
    }

    public static Specification<EncouragementType> isActive(Boolean isActive) {
        return (root, query, criteriaBuilder) -> isActive == null ? null :
                criteriaBuilder.equal(root.get("isActive"), isActive);
    }

    public static Specification<EncouragementType> hasNatureType(Byte natureType) {
        return (root, query, criteriaBuilder) -> natureType == null ? null :
                criteriaBuilder.equal(root.get("natureType"), natureType);
    }
}
