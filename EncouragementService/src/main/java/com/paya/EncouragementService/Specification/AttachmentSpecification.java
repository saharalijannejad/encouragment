package com.paya.EncouragementService.Specification;

import com.paya.EncouragementService.entity.Attachment;
import org.springframework.data.jpa.domain.Specification;

public class AttachmentSpecification {

    public static Specification<Attachment> filterByQuranicEncouragementId(String quranicId) {
        return (root, query, criteriaBuilder) ->
                quranicId == null ? null : criteriaBuilder.equal(root.get("attachmentQuranicEncouragementId"), quranicId);
    }

    public static Specification<Attachment> filterByGradeEncouragementId(String gradeId) {
        return (root, query, criteriaBuilder) ->
                gradeId == null ? null : criteriaBuilder.equal(root.get("attachmentGradeEncouragementId"), gradeId);
    }
}
