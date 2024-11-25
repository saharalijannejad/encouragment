package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.QuranicEncouragement;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class QuranicEncouragementSpecification {

    public static Specification<QuranicEncouragement> hasQuranicEncouragementId(String quranicEncouragementId) {
        return (root, query, criteriaBuilder) -> quranicEncouragementId == null ? null : criteriaBuilder.equal(root.get("quranicEncouragementId"), quranicEncouragementId);
    }

    public static Specification<QuranicEncouragement> hasQuranicSeniorityId(String quranicSeniorityId) {
        return (root, query, criteriaBuilder) -> quranicSeniorityId == null ? null : criteriaBuilder.equal(root.get("quranicSeniorityId"), quranicSeniorityId);
    }

    public static Specification<QuranicEncouragement> hasRegistrarPersonnelId(String registrarPersonnelId) {
        return (root, query, criteriaBuilder) -> registrarPersonnelId == null ? null : criteriaBuilder.equal(root.get("registrarPersonnelId"), registrarPersonnelId);
    }

    public static Specification<QuranicEncouragement> hasRelatedPersonnelId(String relatedPersonnelId) {
        return (root, query, criteriaBuilder) -> relatedPersonnelId == null ? null : criteriaBuilder.equal(root.get("relatedPersonnelId"), relatedPersonnelId);
    }

    public static Specification<QuranicEncouragement> hasCreatedAt(LocalDateTime createdAt) {
        return (root, query, criteriaBuilder) -> createdAt == null ? null : criteriaBuilder.equal(root.get("createdAt"), createdAt);
    }

    public static Specification<QuranicEncouragement> hasAmount(Byte amount) {
        return (root, query, criteriaBuilder) -> amount == null ? null : criteriaBuilder.equal(root.get("amount"), amount);
    }

    public static Specification<QuranicEncouragement> hasUpdatedAt(LocalDateTime updatedAt) {
        return (root, query, criteriaBuilder) -> updatedAt == null ? null : criteriaBuilder.equal(root.get("updatedAt"), updatedAt);
    }
}
