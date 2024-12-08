package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import com.paya.EncouragementService.specification.EncouragementTypeSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
        // بررسی اینکه عنوان نال نباشد
        if (dto.getEncouragementTypeTitle() == null || dto.getEncouragementTypeTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("عنوان نباید خالی یا نال باشد!"); // پرتاب استثنا در صورت نال بودن
        }

        // بررسی اینکه آیا عنوان تکراری وجود دارد
        repository.findByEncouragementTypeTitle(dto.getEncouragementTypeTitle())
                .ifPresent(e -> {
                    throw new IllegalArgumentException("عنوان نباید تکراری باشد!"); // پرتاب استثنا در صورت وجود عنوان مشابه
                });

        // ساختن موجودیت (Entity) از DTO
        EncouragementType entity = EncouragementType.builder()
                .encouragementTypeTitle(dto.getEncouragementTypeTitle())
                .encouragementTypeIsActive(dto.isEncouragementTypeIsActive())
                .encouragementTypeNatureType(dto.getEncouragementTypeNatureType())
                .build();

        // ذخیره و برگشت موجودیت
        return repository.save(entity);

    }

    public EncouragementType update(UUID id, EncouragementTypeDTO dto) {
        EncouragementType entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EncouragementType not found with ID: " + id));

        if (!entity.getEncouragementTypeTitle().equals(dto.getEncouragementTypeTitle())) {
            repository.findByEncouragementTypeTitle(dto.getEncouragementTypeTitle())
                    .ifPresent(e -> {
                        throw new IllegalArgumentException("عنوان نباید تکراری باشد!");
                    });
        }

        entity.setEncouragementTypeTitle(dto.getEncouragementTypeTitle());
        entity.setEncouragementTypeIsActive(dto.isEncouragementTypeIsActive());
        entity.setEncouragementTypeNatureType(dto.getEncouragementTypeNatureType());
        return repository.save(entity);
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("EncouragementType not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
