package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EducationalLevelGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;
import java.util.UUID;

public interface EducationalLevelGradeRepository extends JpaRepository<EducationalLevelGrade, UUID>, JpaSpecificationExecutor<EducationalLevelGrade> {
    Optional<EducationalLevelGrade> findByEducationalLevelGradeDegree(Integer degree);
}
