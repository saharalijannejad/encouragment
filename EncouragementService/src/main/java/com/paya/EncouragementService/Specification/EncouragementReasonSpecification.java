package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementReason;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonSpecification {

    public static Specification<EncouragementReason> hasTitle(String title) {
        return (root, query, builder) ->
                title != null ? builder.like(root.get("encouragementReasonTitle"), "%" + title + "%") : null;
    }

    public static Specification<EncouragementReason> isActive(Boolean isActive) {
        return (root, query, builder) ->
                isActive != null ? builder.equal(root.get("encouragementReasonIsActive"), isActive) : null;
    }
}
