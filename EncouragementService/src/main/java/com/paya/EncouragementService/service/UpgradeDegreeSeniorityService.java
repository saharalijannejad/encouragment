package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import com.paya.EncouragementService.dto.UpgradeDegreeSeniorityDTO;
import com.paya.EncouragementService.repository.UpgradeDegreeSeniorityRepository;
import com.paya.EncouragementService.Specification.UpgradeDegreeSenioritySpecification;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class UpgradeDegreeSeniorityService {

    private final UpgradeDegreeSeniorityRepository repository;

    @Autowired
    public UpgradeDegreeSeniorityService(UpgradeDegreeSeniorityRepository repository) {
        this.repository = repository;
    }

    // Create or Update
    public UpgradeDegreeSeniorityDTO save(UpgradeDegreeSeniorityDTO dto) {
        UpgradeDegreeSeniority entity = new UpgradeDegreeSeniority();
        entity.setId(dto.getId());
        entity.setFromDegree(dto.getFromDegree());
        entity.setToDegree(dto.getToDegree());
        entity.setIsActive(dto.getIsActive());
        entity.setMaxAmount(dto.getMaxAmount());

        entity = repository.save(entity);

        return convertToDTO(entity);
    }

    // Get by ID
    public Optional<UpgradeDegreeSeniorityDTO> getById(String id) {
        return repository.findById(id).map(this::convertToDTO);
    }

    // Delete by ID
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    // Get all with filters and pagination
    public Page<UpgradeDegreeSeniorityDTO> getAllWithFilters(UpgradeDegreeSeniorityDTO filters, Pageable pageable) {
        Specification<UpgradeDegreeSeniority> spec = Specification.where(null);
        spec = spec.and(UpgradeDegreeSenioritySpecification.hasId(filters.getId()))
                .and(UpgradeDegreeSenioritySpecification.hasFromDegree(filters.getFromDegree()))
                .and(UpgradeDegreeSenioritySpecification.hasToDegree(filters.getToDegree()))
                .and(UpgradeDegreeSenioritySpecification.isActive(filters.getIsActive()))
                .and(UpgradeDegreeSenioritySpecification.hasMaxAmount(filters.getMaxAmount()));

        Page<UpgradeDegreeSeniority> result = repository.findAll(spec, pageable);
        return result.map(this::convertToDTO);
    }

    private UpgradeDegreeSeniorityDTO convertToDTO(UpgradeDegreeSeniority entity) {
        UpgradeDegreeSeniorityDTO dto = new UpgradeDegreeSeniorityDTO();
        dto.setId(entity.getId());
        dto.setFromDegree(entity.getFromDegree());
        dto.setToDegree(entity.getToDegree());
        dto.setIsActive(entity.getIsActive());
        dto.setMaxAmount(entity.getMaxAmount());
        return dto;
    }
}
