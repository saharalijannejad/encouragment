package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EncouragementReviewRepository extends JpaRepository<EncouragementReview, String>, JpaSpecificationExecutor<EncouragementReview> {
}
