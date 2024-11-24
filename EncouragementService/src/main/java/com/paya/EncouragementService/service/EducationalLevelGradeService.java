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

@Service
public class EducationalLevelGradeService {

    @Autowired
    private EducationalLevelGradeRepository repository;

    // Get all records with filters and pagination
    public Page<EducationalLevelGradeDTO> getAllPagedWithFilters(
            String id,
            Byte degree,
            String grade,
            Boolean status,
            int page,
            int size) {

        Specification<EducationalLevelGrade> spec = EducationalLevelGradeSpecification.getFilterSpecification(id, degree, grade, status);
        Page<EducationalLevelGrade> entityPage = repository.findAll(spec, PageRequest.of(page, size));
        return entityPage.map(this::convertToDTO);
    }

    // Get a record by ID
    public EducationalLevelGradeDTO getById(String id) {
        Optional<EducationalLevelGrade> entity = repository.findById(id);
        return entity.map(this::convertToDTO).orElse(null);
    }

    // Create or Update a record
    public EducationalLevelGradeDTO createOrUpdate(EducationalLevelGradeDTO dto) {
        EducationalLevelGrade entity = convertToEntity(dto);
        EducationalLevelGrade saved = repository.save(entity);
        return convertToDTO(saved);
    }

    // Delete by ID
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    private EducationalLevelGradeDTO convertToDTO(EducationalLevelGrade entity) {
        EducationalLevelGradeDTO dto = new EducationalLevelGradeDTO();
        dto.setId(entity.getId());
        dto.setDegree(entity.getDegree());
        dto.setGrade(entity.getGrade());
        dto.setStatus(entity.getStatus());
        return dto;
    }

    private EducationalLevelGrade convertToEntity(EducationalLevelGradeDTO dto) {
        EducationalLevelGrade entity = new EducationalLevelGrade();
        entity.setId(dto.getId());
        entity.setDegree(dto.getDegree());
        entity.setGrade(dto.getGrade());
        entity.setStatus(dto.getStatus());
        return entity;
    }
}
