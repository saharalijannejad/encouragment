package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class EncouragementReasonTypeSpecification {

    public static Specification<EncouragementReasonType> hasReasonId(UUID reasonId) {
        return (root, query, cb) -> reasonId != null ? cb.equal(root.get("encouragementReasonId"), reasonId) : null;
    }

    public static Specification<EncouragementReasonType> hasTypeId(UUID typeId) {
        return (root, query, cb) -> typeId != null ? cb.equal(root.get("encouragementTypeId"), typeId) : null;
    }

    public static Specification<EncouragementReasonType> hasTitle(String title) {
        return (root, query, cb) -> title != null ? cb.like(cb.lower(root.get("durationType")), "%" + title.toLowerCase() + "%") : null;
    }

    public static Specification<EncouragementReasonType> isTypeUnique(UUID reasonId, UUID typeId) {
        return (root, query, cb) -> cb.and(
                cb.equal(root.get("encouragementReasonId"), reasonId),
                cb.equal(root.get("encouragementTypeId"), typeId)
        );
    }


}
