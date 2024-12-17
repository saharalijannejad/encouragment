package com.paya.EncouragementService.repository;


import com.paya.EncouragementService.entity.RankLevelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RankLevelRepository extends JpaRepository<RankLevelEntity, Long> {
}