package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface EncouragementReasonRepository extends JpaRepository<EncouragementReason, String>, JpaSpecificationExecutor<EncouragementReason> {

    boolean existsByEncouragementReasonTitle(String title);
}