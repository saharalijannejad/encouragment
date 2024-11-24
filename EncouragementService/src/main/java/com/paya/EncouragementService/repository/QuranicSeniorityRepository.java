package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.QuranicSeniority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

public interface QuranicSeniorityRepository extends JpaRepository<QuranicSeniority, String>, JpaSpecificationExecutor<QuranicSeniority> {
}