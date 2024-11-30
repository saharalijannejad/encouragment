package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.Encouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EncouragementRepository extends JpaRepository<Encouragement, String>, JpaSpecificationExecutor<Encouragement> {
}
