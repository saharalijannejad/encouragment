package com.paya.EncouragementService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface EncouragementTypeRepository extends JpaRepository<com.paya.encouragementservice.entity.EncouragementType, String>, JpaSpecificationExecutor<com.paya.encouragementservice.entity.EncouragementType> {

    // Check if a title already exists
    boolean existsByEncouragementTypeTitle(String encouragementTypeTitle);
}