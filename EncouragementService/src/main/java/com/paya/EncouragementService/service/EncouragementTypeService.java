package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementTypeSpecification;
import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository repository;

    public List<EncouragementType> getEncouragementTypes(String title, Boolean isActive, Integer natureType) {
        Specification<EncouragementType> spec = Specification.where(EncouragementTypeSpecification.filterByTitle(title))
                .and(EncouragementTypeSpecification.filterByStatus(isActive))
                .and(EncouragementTypeSpecification.filterByNatureType(natureType));
        return repository.findAll(spec);
    }

    public EncouragementType createOrUpdateEncouragementType(EncouragementTypeDTO dto) {
        EncouragementType entity;

        if (dto.getEncouragementTypeId() != null) {
            // Find existing entity for update
            entity = repository.findById(dto.getEncouragementTypeId())
                    .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        } else {
            // Create new entity
            entity = new EncouragementType();
            entity.setEncouragementTypeId(UUID.randomUUID().toString().replace("-", ""));
        }

        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.getEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());

        return repository.save(entity);
    }
    public Optional<EncouragementType> getEncouragementTypeById(String id) {
        return repository.findById(id);
    }

    public void deleteEncouragementType(String id) {
        repository.deleteById(id);
    }
}
