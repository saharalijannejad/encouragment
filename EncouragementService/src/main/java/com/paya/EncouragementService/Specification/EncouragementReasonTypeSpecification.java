package com.paya.EncouragementService.Specification;


import com.paya.EncouragementService.entity.EncouragementReasonType;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonTypeSpecification {

    public static Specification<EncouragementReasonType> hasField(String fieldName, Object value) {
        return (root, query, criteriaBuilder) -> {
            if (value == null) {
                return criteriaBuilder.conjunction(); // Ignore null values
            }
            return criteriaBuilder.equal(root.get(fieldName), value);
        };
    }

    public static Specification<EncouragementReasonType> hasMaxAmount(Double maxAmount) {
        return (root, query, criteriaBuilder) -> maxAmount == null ?
                criteriaBuilder.conjunction() :
                criteriaBuilder.equal(root.get("encouragementReasonTypeMaxAmount"), maxAmount);
    }

    // Add similar methods for other fields as needed.
}
