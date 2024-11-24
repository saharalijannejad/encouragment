package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementTypeSpecification;
import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository repository;

    // Get All with Pagination and Filtering
    public Page<EncouragementType> getAll(Pageable pageable, String title, Boolean isActive, Byte natureType) {
        Specification<EncouragementType> spec = Specification
                .where(EncouragementTypeSpecification.hasTitle(title))
                .and(EncouragementTypeSpecification.isActive(isActive))
                .and(EncouragementTypeSpecification.hasNatureType(natureType));

        return repository.findAll(spec, pageable);
    }

    // Get by ID
    public Optional<EncouragementType> getById(String id) {
        return repository.findById(id);
    }

    // Create
    public EncouragementType create(EncouragementTypeDTO dto) {
        EncouragementType entity = new EncouragementType();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setIsActive(dto.getIsActive());
        entity.setNatureType(dto.getNatureType());
        return repository.save(entity);
    }

    // Update
    public EncouragementType update(String id, EncouragementTypeDTO dto) {
        return repository.findById(id).map(existing -> {
            if (dto.getTitle() != null) existing.setTitle(dto.getTitle());
            if (dto.getIsActive() != null) existing.setIsActive(dto.getIsActive());
            if (dto.getNatureType() != null) existing.setNatureType(dto.getNatureType());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Encouragement Type not found"));
    }

    // Delete
    public void delete(String id) {
        repository.deleteById(id);
    }
}
