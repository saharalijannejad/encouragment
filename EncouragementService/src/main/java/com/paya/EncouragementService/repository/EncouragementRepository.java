package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.Encouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface EncouragementRepository extends JpaRepository<Encouragement, UUID> {


    List<Encouragement> findByEncouragementRelatedPersonnelIdIn(List<UUID> relatedPersonnelIds);


    List<Encouragement> findByEncouragementRegistrarPersonnelId(UUID registrarPersonnelId);


    List<Encouragement> findByEncouragementRelatedPersonnelIdInAndEncouragementRegistrarPersonnelId(
            List<UUID> relatedPersonnelIds, UUID registrarPersonnelId);
}
