package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class EncouragementTypeSpecification {

    public static Specification<EncouragementType> hasTitle(String title) {
        return (root, query, builder) -> title == null ? null : builder.like(root.get("encouragementTypeTitle"), "%" + title + "%");
    }

    public static Specification<EncouragementType> isActive(Boolean isActive) {
        return (root, query, builder) -> isActive == null ? null : builder.equal(root.get("encouragementTypeIsActive"), isActive);
    }

    public static Specification<EncouragementType> hasNatureType(Integer natureType) {
        return (root, query, builder) -> natureType == null ? null : builder.equal(root.get("encouragementTypeNatureType"), natureType);
    }
}
