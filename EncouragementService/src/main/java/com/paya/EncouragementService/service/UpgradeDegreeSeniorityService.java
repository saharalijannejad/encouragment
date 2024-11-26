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
        UpgradeDegreeSeniority entity = new UpgradeDegreeSeniority();
        entity.setUpgradeDegreeSeniorityId(UUID.randomUUID().toString().replace("-", ""));
        entity.setUpgradeDegreeSeniorityFromDegree(dto.getUpgradeDegreeSeniorityFromDegree());
        entity.setUpgradeDegreeSeniorityToDegree(dto.getUpgradeDegreeSeniorityToDegree());
        entity.setUpgradeDegreeSeniorityIsActive(dto.getUpgradeDegreeSeniorityIsActive());
        entity.setUpgradeDegreeSeniorityMaxAmount(dto.getUpgradeDegreeSeniorityMaxAmount());
        return repository.save(entity);
    }

    public UpgradeDegreeSeniority updateUpgradeDegreeSeniority(UpgradeDegreeSeniorityDTO dto) {
        UpgradeDegreeSeniority entity = repository.findById(dto.getUpgradeDegreeSeniorityId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setUpgradeDegreeSeniorityFromDegree(dto.getUpgradeDegreeSeniorityFromDegree());
        entity.setUpgradeDegreeSeniorityToDegree(dto.getUpgradeDegreeSeniorityToDegree());
        entity.setUpgradeDegreeSeniorityIsActive(dto.getUpgradeDegreeSeniorityIsActive());
        entity.setUpgradeDegreeSeniorityMaxAmount(dto.getUpgradeDegreeSeniorityMaxAmount());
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

    public void deleteUpgradeDegreeSeniority(String id) {
        repository.deleteById(id);
    }

    public Optional<UpgradeDegreeSeniority> getUpgradeDegreeSeniorityById(String id) {
        return repository.findById(id);
    }
}
