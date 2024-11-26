package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementReasonTypeDTO;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import com.paya.EncouragementService.Specification.EncouragementReasonTypeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementReasonTypeService {

    @Autowired
    private EncouragementReasonTypeRepository repository;

    public EncouragementReasonType createEncouragementReasonType(EncouragementReasonTypeDTO dto) {
        EncouragementReasonType entity = new EncouragementReasonType();
        entity.setId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementReasonId(dto.getEncouragementReasonId());
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setMaxAmount(dto.getMaxAmount());
        entity.setMaxDuration(dto.getMaxDuration());
        entity.setDurationType(dto.getDurationType());
        return repository.save(entity);
    }

    public EncouragementReasonType updateEncouragementReasonType(EncouragementReasonTypeDTO dto) {
        EncouragementReasonType entity = repository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setEncouragementReasonId(dto.getEncouragementReasonId());
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setMaxAmount(dto.getMaxAmount());
        entity.setMaxDuration(dto.getMaxDuration());
        entity.setDurationType(dto.getDurationType());
        return repository.save(entity);
    }

    public Page<EncouragementReasonType> getEncouragementReasonTypes(String reasonId, String typeId, Integer durationType, int page, int size) {
        Specification<EncouragementReasonType> spec = Specification
                .where(EncouragementReasonTypeSpecification.filterByEncouragementReasonId(reasonId))
                .and(EncouragementReasonTypeSpecification.filterByEncouragementTypeId(typeId))
                .and(EncouragementReasonTypeSpecification.filterByDurationType(durationType));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteEncouragementReasonType(String id) {
        repository.deleteById(id);
    }

    public Optional<EncouragementReasonType> getEncouragementReasonTypeById(String id) {
        return repository.findById(id);
    }
}
