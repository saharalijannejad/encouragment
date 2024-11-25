package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.QuranicEncouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface QuranicEncouragementRepository extends JpaRepository<QuranicEncouragement, String>, JpaSpecificationExecutor<QuranicEncouragement> {
}