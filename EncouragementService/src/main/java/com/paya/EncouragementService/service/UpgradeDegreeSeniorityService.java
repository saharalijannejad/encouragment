package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.UpgradeDegreeSenioritySpecification;
import com.paya.EncouragementService.dto.UpgradeDegreeSeniorityDTO;
import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import com.paya.EncouragementService.repository.UpgradeDegreeSeniorityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UpgradeDegreeSeniorityService {

    @Autowired
    private UpgradeDegreeSeniorityRepository repository;

    public UpgradeDegreeSeniority createUpgradeDegreeSeniority(UpgradeDegreeSeniorityDTO dto) {
        // بررسی خالی یا نال بودن فیلدهای کلیدی
        if (dto.getUpgradeDegreeSeniorityFromDegree() == null) {
            throw new IllegalArgumentException("FromDegree must not be null.");
        }

        // بررسی تکراری بودن UpgradeDegreeSeniorityFromDegree
        repository.findByUpgradeDegreeSeniorityFromDegree(dto.getUpgradeDegreeSeniorityFromDegree())
                .ifPresent(e -> {
                    throw new IllegalArgumentException("FromDegree must be unique.");
                });

        // ایجاد موجودیت
        UpgradeDegreeSeniority entity = UpgradeDegreeSeniority.builder()
                .upgradeDegreeSeniorityId(UUID.randomUUID())
                .upgradeDegreeSeniorityFromDegree(dto.getUpgradeDegreeSeniorityFromDegree())
                .upgradeDegreeSeniorityToDegree(dto.getUpgradeDegreeSeniorityToDegree())
                .upgradeDegreeSeniorityIsActive(dto.getUpgradeDegreeSeniorityIsActive())
                .upgradeDegreeSeniorityMaxAmount(dto.getUpgradeDegreeSeniorityMaxAmount())
                .build();

        // ذخیره موجودیت
        return repository.save(entity);
    }

    public UpgradeDegreeSeniority updateUpgradeDegreeSeniority(UpgradeDegreeSeniorityDTO dto) {
        // Validate that the ID is provided
        if (dto.getUpgradeDegreeSeniorityId() == null) {
            throw new IllegalArgumentException("UpgradeDegreeSeniority ID must not be null");
        }

        // Fetch the entity by ID or throw an exception if not found
        UpgradeDegreeSeniority entity = repository.findById(dto.getUpgradeDegreeSeniorityId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Entity with ID " + dto.getUpgradeDegreeSeniorityId() + " not found"));

        // Update the fields from the DTO
        entity.setUpgradeDegreeSeniorityFromDegree(dto.getUpgradeDegreeSeniorityFromDegree());
        entity.setUpgradeDegreeSeniorityToDegree(dto.getUpgradeDegreeSeniorityToDegree());
        entity.setUpgradeDegreeSeniorityIsActive(dto.getUpgradeDegreeSeniorityIsActive());
        entity.setUpgradeDegreeSeniorityMaxAmount(dto.getUpgradeDegreeSeniorityMaxAmount());

        // Save and return the updated entity
        return repository.save(entity);
    }

    public Page<UpgradeDegreeSeniority> getUpgradeDegreeSeniorities(Integer fromDegree, Integer toDegree, Boolean isActive, Integer maxAmount, int page, int size) {
        Specification<UpgradeDegreeSeniority> spec = Specification
                .where(UpgradeDegreeSenioritySpecification.filterByFromDegree(fromDegree))
                .and(UpgradeDegreeSenioritySpecification.filterByToDegree(toDegree))
                .and(UpgradeDegreeSenioritySpecification.filterByStatus(isActive))
                .and(UpgradeDegreeSenioritySpecification.filterByMaxAmount(maxAmount));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteUpgradeDegreeSeniority(UUID id) {
        repository.deleteById(id);
    }

    public Optional<UpgradeDegreeSeniority> getUpgradeDegreeSeniorityById(UUID id) {
        return repository.findById(id);
    }
}
