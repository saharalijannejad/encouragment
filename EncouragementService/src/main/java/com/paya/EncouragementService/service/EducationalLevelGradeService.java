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




    public EducationalLevelGrade createEducationalLevelGrade(EducationalLevelGradeDTO dto) {

        Optional<EducationalLevelGrade> existing = repository.findByEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Degree must be unique.");
        }

        EducationalLevelGrade entity = new EducationalLevelGrade();
        entity.setEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        entity.setEducationalLevelGradeGradeId(dto.getEducationalLevelGradeGradeId());
        entity.setEducationalLevelGradeIsActive(dto.getEducationalLevelGradeIsActive());
        return repository.save(entity);
    }


    public EducationalLevelGrade updateEducationalLevelGrade(EducationalLevelGradeDTO dto) {

        EducationalLevelGrade entity = repository.findById(dto.getEducationalLevelGradeId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));


        Optional<EducationalLevelGrade> existingDegree = repository.findByEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        existingDegree.ifPresent(existing -> {
            if (!existing.getEducationalLevelGradeId().equals(dto.getEducationalLevelGradeId())) {
                throw new IllegalArgumentException("Degree must be unique.");
            }
        });


        entity.setEducationalLevelGradeDegree(dto.getEducationalLevelGradeDegree());
        entity.setEducationalLevelGradeGradeId(dto.getEducationalLevelGradeGradeId());
        entity.setEducationalLevelGradeIsActive(dto.getEducationalLevelGradeIsActive());

        return repository.save(entity);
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
