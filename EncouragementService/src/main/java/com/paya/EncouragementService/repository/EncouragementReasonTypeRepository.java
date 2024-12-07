package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EncouragementReasonTypeRepository
        extends JpaRepository<EncouragementReasonType, UUID>, JpaSpecificationExecutor<EncouragementReasonType> {

  //  List<EncouragementReasonType> findByReasonTitle(String reasonTitle);

}

