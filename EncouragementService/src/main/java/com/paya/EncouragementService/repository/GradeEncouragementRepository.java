package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.GradeEncouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GradeEncouragementRepository extends JpaRepository<GradeEncouragement, String>, JpaSpecificationExecutor<GradeEncouragement> {
}