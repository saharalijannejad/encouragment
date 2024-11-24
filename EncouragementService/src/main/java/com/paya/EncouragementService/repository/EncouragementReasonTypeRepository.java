package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EncouragementReasonTypeRepository extends JpaRepository<EncouragementReasonType, String>, JpaSpecificationExecutor<EncouragementReasonType> {

}
