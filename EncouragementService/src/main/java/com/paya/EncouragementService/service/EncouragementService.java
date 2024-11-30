package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.repository.EncouragementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class EncouragementService {

    @Autowired
    private EncouragementRepository repository;

    public Encouragement createEncouragement(EncouragementDTO dto) {
        Encouragement entity = new Encouragement();
        entity.setEncouragementId(UUID.randomUUID().toString().replace("-", ""));
        entity.setRelatedPersonnelId(dto.getRelatedPersonnelId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setApproverPersonnelId(dto.getApproverPersonnelId());
        entity.setReasonTypeId(dto.getReasonTypeId());
        entity.setEncouragementNumber(UUID.randomUUID().toString().substring(0, 15));
        entity.setCreatedAt(LocalDate.now());
        entity.setEncouragementAmount(dto.getEncouragementAmount());
        entity.setAmountType(dto.getAmountType());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());
        entity.setApprovedAt(dto.getApprovedAt());
        return repository.save(entity);
    }

    public Encouragement updateEncouragement(EncouragementDTO dto) {
        Encouragement entity = repository.findById(dto.getEncouragementId())
                .orElseThrow(() -> new IllegalArgumentException("Encouragement not found"));
        entity.setStatus(dto.getStatus());
        entity.setEncouragementAmount(dto.getEncouragementAmount());
        entity.setAmountType(dto.getAmountType());
        entity.setDescription(dto.getDescription());
        entity.setApprovedAt(dto.getApprovedAt());
        return repository.save(entity);
    }

    public Page<Encouragement> filterEncouragements(Specification<Encouragement> spec, int page, int size) {
        return repository.findAll(spec, PageRequest.of(page, size));
    }
}
