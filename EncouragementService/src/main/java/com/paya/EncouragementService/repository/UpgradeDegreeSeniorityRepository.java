package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

public interface UpgradeDegreeSeniorityRepository extends JpaRepository<UpgradeDegreeSeniority, String>, JpaSpecificationExecutor<UpgradeDegreeSeniority> {
}