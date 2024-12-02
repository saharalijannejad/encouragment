package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.Encouragement;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class EncouragementSpecification {

    public static Specification<Encouragement> filterByRelatedPersonnelIds(List<String> relatedPersonnelIds) {
        return (root, query, criteriaBuilder) ->
                relatedPersonnelIds == null || relatedPersonnelIds.isEmpty() ? null :
                        criteriaBuilder.isMember(relatedPersonnelIds, root.get("encouragementRelatedPersonnelIds"));
    }

    public static Specification<Encouragement> filterByStatus(Integer status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("encouragementStatus"), status);
    }

    public static Specification<Encouragement> filterByRegistrarId(String registrarPersonnelId) {
        return (root, query, criteriaBuilder) ->
                registrarPersonnelId == null ? null : criteriaBuilder.equal(root.get("encouragementRegistrarPersonnelId"), registrarPersonnelId);
    }
}
