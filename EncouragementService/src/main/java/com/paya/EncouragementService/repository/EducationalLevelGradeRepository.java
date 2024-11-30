package com.paya.EncouragementService.repository;

import com.paya.EncouragementService.entity.EducationalLevelGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;

public interface EducationalLevelGradeRepository extends JpaRepository<EducationalLevelGrade, String>, JpaSpecificationExecutor<EducationalLevelGrade> {

    Optional<EducationalLevelGrade> findByEducationalLevelGradeDegree(Integer degree);

}
