package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EncouragementTypeRepository extends JpaRepository<EncouragementType, UUID>, JpaSpecificationExecutor<EncouragementType>

{
    Optional<EncouragementType> findByEncouragementTypeTitle(String title);
    List<EncouragementType> findAll();
    Optional<EncouragementType> findByEncouragementTypeId(UUID encouragementTypeId);


}