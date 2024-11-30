package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import com.paya.EncouragementService.Specification.EncouragementTypeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository repository;

    // Create a new EncouragementType
    public EncouragementType createEncouragementType(EncouragementTypeDTO dto) {
        if (repository.existsByEncouragementTypeTitle(dto.getEncouragementTypeTitle())) {
            throw new IllegalArgumentException("Title already exists: " + dto.getEncouragementTypeTitle());
        }
        EncouragementType entity = new EncouragementType();
        entity.setEncouragementTypeId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.getEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());
        return repository.save(entity);
    }

    // Update an existing EncouragementType
    public EncouragementType updateEncouragementType(EncouragementTypeDTO dto) {
        Optional<EncouragementType> existingEntity = repository.findById(dto.getEncouragementTypeId());
        if (existingEntity.isEmpty()) {
            throw new IllegalArgumentException("Entity with ID not found: " + dto.getEncouragementTypeId());
        }
        if (repository.existsByEncouragementTypeTitle(dto.getEncouragementTypeTitle())) {
            throw new IllegalArgumentException("Title already exists: " + dto.getEncouragementTypeTitle());
        }
        EncouragementType entity = existingEntity.get();
        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.getEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());
        return repository.save(entity);
    }

    // Pagination with Filtering
    public Page<EncouragementType> getEncouragementTypes(String title, Boolean isActive, Integer natureType, int page, int size) {
        Specification<EncouragementType> spec = Specification
                .where(EncouragementTypeSpecification.filterByTitle(title))
                .and(EncouragementTypeSpecification.filterByStatus(isActive))
                .and(EncouragementTypeSpecification.filterByNatureType(natureType));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete an EncouragementType
    public void deleteEncouragementType(String id) {
        repository.deleteById(id);
    }

    public Optional<EncouragementType> getEncouragementTypeById(String id) {
        return repository.findById(id);
    }
}
