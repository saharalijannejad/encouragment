package com.paya.EncouragementService.service;


import com.paya.EncouragementService.dto.EducationalLevelGradeDTO;
import com.paya.EncouragementService.entity.EducationalLevelGrade;
import com.paya.EncouragementService.repository.EducationalLevelGradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EducationalLevelGradeService {

    @Autowired
    private EducationalLevelGradeRepository repository;

    public Page<EducationalLevelGradeDTO> getAllPaged(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .map(this::convertToDTO);
    }

    public EducationalLevelGradeDTO getById(String id) {
        Optional<EducationalLevelGrade> entity = repository.findById(id);
        return entity.map(this::convertToDTO).orElse(null);
    }

    public EducationalLevelGradeDTO createOrUpdate(EducationalLevelGradeDTO dto) {
        EducationalLevelGrade entity = convertToEntity(dto);
        EducationalLevelGrade saved = repository.save(entity);
        return convertToDTO(saved);
    }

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
