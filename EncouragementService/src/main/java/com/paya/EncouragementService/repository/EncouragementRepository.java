package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.Encouragement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface EncouragementRepository extends JpaRepository<Encouragement, String>, JpaSpecificationExecutor<Encouragement> {

    // متد برای پیدا کردن تشویق‌ها بر اساس شناسه‌های تشویق شونده
    List<Encouragement> findByEncouragementRelatedPersonnelIdsIn(List<String> relatedPersonnelIds);
}