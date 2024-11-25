package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
public interface EncouragementTypeRepository extends JpaRepository<EncouragementType, String> {
}