package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementSpecification;
import com.paya.EncouragementService.dto.EncouragementDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.repository.EncouragementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementService {

    @Autowired
    private EncouragementRepository repository;

    // Create a new Encouragement
    public Encouragement createEncouragement(EncouragementDTO dto) {
        Encouragement entity = new Encouragement();
        entity.setEncouragementId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementRelatedPersonnelIds(dto.getEncouragementRelatedPersonnelIds());
        entity.setEncouragementRegistrarPersonnelId(dto.getEncouragementRegistrarPersonnelId());
        entity.setEncouragementApproverPersonnelId(dto.getEncouragementApproverPersonnelId());
        entity.setEncouragementReasonTypeId(dto.getEncouragementReasonTypeId());
        entity.setEncouragementNumber(dto.getEncouragementNumber());
        entity.setEncouragementCreatedAt(dto.getEncouragementCreatedAt());
        entity.setEncouragementAmount(dto.getEncouragementAmount());
        entity.setEncouragementAmountType(dto.getEncouragementAmountType());
        entity.setEncouragementDescription(dto.getEncouragementDescription());
        entity.setEncouragementStatus(dto.getEncouragementStatus());
        entity.setEncouragementApprovedAt(dto.getEncouragementApprovedAt());
        return repository.save(entity);
    }

    // Update an existing Encouragement
    public Encouragement updateEncouragement(String encouragementId, EncouragementDTO dto) {
        Optional<Encouragement> existingEncouragement = repository.findById(encouragementId);
        if (existingEncouragement.isPresent()) {
            Encouragement entity = existingEncouragement.get();
            entity.setEncouragementRelatedPersonnelIds(dto.getEncouragementRelatedPersonnelIds());
            entity.setEncouragementRegistrarPersonnelId(dto.getEncouragementRegistrarPersonnelId());
            entity.setEncouragementApproverPersonnelId(dto.getEncouragementApproverPersonnelId());
            entity.setEncouragementReasonTypeId(dto.getEncouragementReasonTypeId());
            entity.setEncouragementNumber(dto.getEncouragementNumber());
            entity.setEncouragementCreatedAt(dto.getEncouragementCreatedAt());
            entity.setEncouragementAmount(dto.getEncouragementAmount());
            entity.setEncouragementAmountType(dto.getEncouragementAmountType());
            entity.setEncouragementDescription(dto.getEncouragementDescription());
            entity.setEncouragementStatus(dto.getEncouragementStatus());
            entity.setEncouragementApprovedAt(dto.getEncouragementApprovedAt());
            return repository.save(entity);
        }
        return null;
    }

    // Get all Encouragements with filters and pagination
    public Page<Encouragement> getAllEncouragements(List<String> relatedPersonnelIds, Integer status, String registrarPersonnelId, int page, int size) {
        Specification<Encouragement> spec = Specification.where(EncouragementSpecification.filterByRelatedPersonnelIds(relatedPersonnelIds))
                .and(EncouragementSpecification.filterByStatus(status))
                .and(EncouragementSpecification.filterByRegistrarId(registrarPersonnelId));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Get a single Encouragement by ID
    public Optional<Encouragement> getEncouragementById(String encouragementId) {
        return repository.findById(encouragementId);
    }

    // Delete an Encouragement by ID
    public void deleteEncouragement(String encouragementId) {
        repository.deleteById(encouragementId);
    }
}
