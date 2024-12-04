package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementTypeSpecification;
import com.paya.EncouragementService.exception.CustomException;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import com.paya.encouragementservice.dto.EncouragementTypeDTO;
import com.paya.encouragementservice.entity.EncouragementType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository repository;

    // Create
    public EncouragementType createEncouragementType(EncouragementTypeDTO dto) {
        if (repository.existsByEncouragementTypeTitle(dto.getEncouragementTypeTitle())) {
            throw new CustomException("title.already.exists", "عنوان تکراری است.");
        }

        EncouragementType entity = new EncouragementType();
        entity.setEncouragementTypeId(UUID.randomUUID().toString());
        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.getEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());
        return repository.save(entity);
    }

    // Update
    public EncouragementType updateEncouragementType(EncouragementTypeDTO dto) {
        EncouragementType entity = repository.findById(dto.getEncouragementTypeId())
                .orElseThrow(() -> new CustomException("entity.not.found", "رکورد یافت نشد."));

        if (repository.existsByEncouragementTypeTitle(dto.getEncouragementTypeTitle()) &&
                !entity.getEncouragementTypeTitle().equals(dto.getEncouragementTypeTitle())) {
            throw new CustomException("title.already.exists", "عنوان تکراری است.");
        }

        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.getEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());
        return repository.save(entity);
    }

    // Delete
    public void deleteEncouragementType(String id) {
        if (!repository.existsById(id)) {
            throw new CustomException("entity.not.found", "رکورد یافت نشد.");
        }
        repository.deleteById(id);
    }

    // Get By ID
    public EncouragementType getEncouragementTypeById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomException("entity.not.found", "رکورد یافت نشد."));
    }

    // Get All
    public List<EncouragementType> getAllEncouragementTypes() {
        return repository.findAll();
    }

    // Filtering
    public List<EncouragementType> filterEncouragementTypes(String title, Boolean isActive, Integer natureType) {
        Specification<EncouragementType> spec = Specification.where(
                EncouragementTypeSpecification.hasTitle(title)
        ).and(
                EncouragementTypeSpecification.isActive(isActive)
        ).and(
                EncouragementTypeSpecification.hasNatureType(natureType)
        );

        return repository.findAll(spec);
    }
}
