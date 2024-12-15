package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.QuranicEncouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface QuranicEncouragementRepository extends JpaRepository<QuranicEncouragement, UUID>, JpaSpecificationExecutor<QuranicEncouragement> {
}