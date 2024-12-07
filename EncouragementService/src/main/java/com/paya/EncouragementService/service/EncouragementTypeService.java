package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import com.paya.EncouragementService.specification.EncouragementTypeSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EncouragementTypeService {

    private final EncouragementTypeRepository repository;

    public Page<EncouragementType> filter(String title, Boolean active, Integer natureType, Pageable pageable) {
        Specification<EncouragementType> spec = Specification.where(
                        EncouragementTypeSpecification.hasTitle(title))
                .and(EncouragementTypeSpecification.isActive(active))
                .and(EncouragementTypeSpecification.hasNatureType(natureType));
        return repository.findAll(spec, pageable);
    }

    public EncouragementType create(EncouragementTypeDTO dto) {
        repository.findByEncouragementTypeTitle(dto.getTitle())
                .ifPresent(e -> {
                    throw new IllegalArgumentException("عنوان نباید تکراری باشد!");
                });

        EncouragementType entity = EncouragementType.builder()
                .encouragementTypeTitle(dto.getTitle())
                .encouragementTypeIsActive(dto.isActive())
                .encouragementTypeNatureType(dto.getNatureType())
                .build();
        return repository.save(entity);
    }

    public EncouragementType update(UUID id, EncouragementTypeDTO dto) {
        EncouragementType entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EncouragementType not found with ID: " + id));

        if (!entity.getEncouragementTypeTitle().equals(dto.getTitle())) {
            repository.findByEncouragementTypeTitle(dto.getTitle())
                    .ifPresent(e -> {
                        throw new IllegalArgumentException("عنوان نباید تکراری باشد!");
                    });
        }

        entity.setEncouragementTypeTitle(dto.getTitle());
        entity.setEncouragementTypeIsActive(dto.isActive());
        entity.setEncouragementTypeNatureType(dto.getNatureType());
        return repository.save(entity);
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("EncouragementType not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
