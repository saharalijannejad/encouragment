package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReason;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EncouragementReasonRepository extends JpaRepository<EncouragementReason, String> {
}
