package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementTypeSpecification;
import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EncouragementTypeService {

    private final EncouragementTypeRepository repository;

    public List<EncouragementTypeDTO> getAllEncouragementTypes() {
        return repository.findAll().stream()
                .map(type -> new EncouragementTypeDTO(type.getEncouragementTypeId(), type.getEncouragementTypeTitle(),
                        type.isEncouragementTypeIsActive(), type.getEncouragementTypeNatureType()))
                .collect(Collectors.toList());
    }

    public EncouragementType create(EncouragementTypeDTO dto) {
        if (dto.getEncouragementTypeTitle() == null || dto.getEncouragementTypeTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("عنوان نباید خالی یا نال باشد!");
        }

        repository.findByEncouragementTypeTitle(dto.getEncouragementTypeTitle())
                .ifPresent(e -> {
                    throw new IllegalArgumentException("عنوان نباید تکراری باشد!");
                });

        EncouragementType entity = EncouragementType.builder()
                .encouragementTypeTitle(dto.getEncouragementTypeTitle())
                .encouragementTypeIsActive(dto.isEncouragementTypeIsActive())
                .encouragementTypeNatureType(dto.getEncouragementTypeNatureType())
                .build();

        return repository.save(entity);
    }

    public EncouragementType update(UUID id, EncouragementTypeDTO dto) {
        // Find the existing entity by ID
        EncouragementType entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EncouragementType not found with ID: " + id));

        // Check if the title is already in use
        repository.findByEncouragementTypeTitle(dto.getEncouragementTypeTitle())
                .ifPresent(existingEntity -> {
                    // If the title matches the current entity's title and there are no changes to isActive or natureType
                    if (existingEntity.getEncouragementTypeId().equals(id)) {
                        boolean isActiveChanged = existingEntity.isEncouragementTypeIsActive() != dto.isEncouragementTypeIsActive();
                        boolean natureTypeChanged = existingEntity.getEncouragementTypeNatureType() != dto.getEncouragementTypeNatureType();

                        // If neither field has changed, throw an exception for a duplicate title
                        if (!isActiveChanged && !natureTypeChanged) {
                            throw new IllegalArgumentException("شرح تکراری نمی‌تواند باشد و تغییرات دیگری ثبت نشده است!");
                        }
                    } else {
                        // If the title is different, it means another entity is using that title, and we should treat it as a duplicate
                        throw new IllegalArgumentException("عنوان وارد شده قبلا استفاده شده است!");
                    }
                });

        // Update the entity values
        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.isEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());

        // Save the updated entity
        return repository.save(entity);
    }


    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("EncouragementType not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    public List<EncouragementTypeDTO> filter(String title, Boolean isActive, Integer natureType) {
        Specification<EncouragementType> spec = Specification.where(null);

        if (title != null && !title.trim().isEmpty()) {
            spec = spec.and(EncouragementTypeSpecification.hasTitle(title));
        }
        if (isActive != null) {
            spec = spec.and(EncouragementTypeSpecification.isActive(isActive));
        }
        if (natureType != null) {
            spec = spec.and(EncouragementTypeSpecification.hasNatureType(natureType));
        }

        return repository.findAll(spec).stream()
                .map(type -> new EncouragementTypeDTO(
                        type.getEncouragementTypeId(),
                        type.getEncouragementTypeTitle(),
                        type.isEncouragementTypeIsActive(),
                        type.getEncouragementTypeNatureType()))
                .collect(Collectors.toList());
    }


    public UUID getEncouragementTypeIdByTitle(String typeTitle) {
        return repository.findByTypeTitle(typeTitle)
                .map(EncouragementType::getEncouragementTypeId)
                .orElse(null);  // اگر پیدا نشد null برمی‌گرداند
    }


}
