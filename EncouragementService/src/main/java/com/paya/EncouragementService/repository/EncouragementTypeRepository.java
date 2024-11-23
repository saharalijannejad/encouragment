package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EncouragementType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EncouragementTypeRepository extends JpaRepository<EncouragementType, String> {
}
