package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.QuranicSeniority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuranicSeniorityRepository extends JpaRepository<QuranicSeniority, String> {
}
