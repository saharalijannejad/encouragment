package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.domain.Specification;

public class EncouragementReasonSpecification {

    public static Specification<EncouragementReason> hasTitle(String title) {
        return (root, query, cb) -> title != null ? cb.like(cb.lower(root.get("encouragementReasonTitle")), "%" + title.toLowerCase() + "%") : null;
    }
}
