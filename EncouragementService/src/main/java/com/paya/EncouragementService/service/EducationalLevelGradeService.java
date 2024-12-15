package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EducationalLevelGradeSpecification;
import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.entity.EducationalLevelGrade;
import com.paya.EncouragementService.repository.EducationalLevelGradeRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class EducationalLevelGradeService {

    @Autowired
    private EducationalLevelGradeRepository repository;



    // Create Method
    // ایجاد رکورد جدید
    public EducationalLevelGrade createEducationalLevelGrade(EducationalLevelGradeDTO dto) {
        // بررسی تکراری بودن درجه
        Optional<EducationalLevelGrade> existing = repository.findByEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Degree must be unique.");
        }

        EducationalLevelGrade entity = new EducationalLevelGrade();
        entity.setEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        entity.setEducationalLevelGradeGradeId(dto.getEducationalLevelGradeGradeId());
        entity.setEducationalLevelGradeIsActive(dto.getEducationalLevelGradeIsActive());
        return repository.save(entity); // شناسه به طور خودکار در اینجا تولید می‌شود
    }

    // Update Method
    // بروزرسانی رکورد
    public EducationalLevelGrade updateEducationalLevelGrade(EducationalLevelGradeDTO dto) {
        // بررسی اینکه رکوردی با شناسه وارد شده وجود دارد
        EducationalLevelGrade entity = repository.findById(dto.getEducationalLevelGradeId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));

        // بررسی تکراری بودن درجه (به جز رکورد فعلی)
        Optional<EducationalLevelGrade> existingDegree = repository.findByEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        existingDegree.ifPresent(existing -> {
            if (!existing.getEducationalLevelGradeId().equals(dto.getEducationalLevelGradeId())) {
                throw new IllegalArgumentException("Degree must be unique.");
            }
        });

        // بروزرسانی رکورد
        entity.setEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        entity.setEducationalLevelGradeGradeId(dto.getEducationalLevelGradeGradeId());
        entity.setEducationalLevelGradeIsActive(dto.getEducationalLevelGradeIsActive());

        return repository.save(entity); // شناسه قبلی حفظ می‌شود و فقط مقادیر دیگر بروزرسانی می‌شود
    }



    // Pagination with Filtering
    public Page<EducationalLevelGrade> getEducationalLevelGrades(Integer degree, String grade, Boolean isActive, int page, int size) {
        Specification<EducationalLevelGrade> spec = Specification
                .where(EducationalLevelGradeSpecification.filterByDegree(degree))
                .and(EducationalLevelGradeSpecification.filterByGrade(grade))
                .and(EducationalLevelGradeSpecification.filterByStatus(isActive));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete
    public void deleteEducationalLevelGrade(UUID id) {
        repository.deleteById(id);
    }

    public Optional<EducationalLevelGrade> getEducationalLevelGradeById(String id) {
        UUID uuid = UUID.fromString(id);
        return repository.findById(uuid);
    }

}
