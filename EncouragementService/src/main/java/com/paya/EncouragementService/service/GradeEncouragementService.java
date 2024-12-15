package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.GradeEncouragementDTO;
import com.paya.EncouragementService.entity.GradeEncouragement;
import com.paya.EncouragementService.repository.GradeEncouragementRepository;
import com.paya.EncouragementService.Specification.GradeEncouragementSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class GradeEncouragementService {

    @Autowired
    private GradeEncouragementRepository repository;


    public GradeEncouragement createGradeEncouragement(GradeEncouragementDTO dto) {
        GradeEncouragement entity = new GradeEncouragement();

        // فقط فیلدهای غیر خودکار (شناسه خودکار با @GeneratedValue ایجاد می‌شود)
        entity.setGradeEncouragementNewGrade(dto.getGradeEncouragementNewGrade());
        entity.setGradeEncouragementRegistrarPersonnelId(dto.getGradeEncouragementRegistrarPersonnelId());
        entity.setGradeEncouragementRelatedPersonnelId(dto.getGradeEncouragementRelatedPersonnelId());
        entity.setGradeEncouragementCreatedAt(dto.getGradeEncouragementCreatedAt());
        entity.setGradeEncouragementUpdatedAt(dto.getGradeEncouragementUpdatedAt());

        // ذخیره موجودیت و برگشت
        return repository.save(entity);
    }

    public GradeEncouragement updateGradeEncouragement(GradeEncouragementDTO dto) {
        // شناسه را به عنوان UUID می‌گیریم
        GradeEncouragement entity = repository.findById(dto.getGradeEncouragementId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));

        // فیلدهای دیگر را از DTO به موجودیت اختصاص می‌دهیم
        entity.setGradeEncouragementNewGrade(dto.getGradeEncouragementNewGrade());
        entity.setGradeEncouragementRegistrarPersonnelId(dto.getGradeEncouragementRegistrarPersonnelId());
        entity.setGradeEncouragementRelatedPersonnelId(dto.getGradeEncouragementRelatedPersonnelId());
        entity.setGradeEncouragementCreatedAt(dto.getGradeEncouragementCreatedAt());
        entity.setGradeEncouragementUpdatedAt(dto.getGradeEncouragementUpdatedAt());

        // موجودیت بروزرسانی شده را ذخیره می‌کنیم
        return repository.save(entity);
    }



    // Pagination with Filtering
    public Page<GradeEncouragement> getGradeEncouragements(Integer newGrade, String registrarPersonnelId, String relatedPersonnelId, java.sql.Date createdAt, java.sql.Date updatedAt, int page, int size) {
        Specification<GradeEncouragement> spec = Specification
                .where(GradeEncouragementSpecification.filterByNewGrade(newGrade))
                .and(GradeEncouragementSpecification.filterByRegistrarPersonnelId(registrarPersonnelId))
                .and(GradeEncouragementSpecification.filterByRelatedPersonnelId(relatedPersonnelId))
                .and(GradeEncouragementSpecification.filterByCreatedAt(createdAt))
                .and(GradeEncouragementSpecification.filterByUpdatedAt(updatedAt));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete a GradeEncouragement
    public void deleteGradeEncouragement(UUID id) {
        repository.deleteById(id);
    }

    public Optional<GradeEncouragement> getGradeEncouragementById(UUID id) {
        return repository.findById(id);
    }
}
