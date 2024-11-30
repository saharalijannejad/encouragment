package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementReasonDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import com.paya.EncouragementService.Specification.EncouragementReasonSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementReasonService {

    @Autowired
    private EncouragementReasonRepository repository;

    // Create a new EncouragementReason
    public EncouragementReason createEncouragementReason(EncouragementReasonDTO dto) {
        if (repository.existsByEncouragementReasonTitle(dto.getEncouragementReasonTitle())) {
            throw new IllegalArgumentException("Title already exists: " + dto.getEncouragementReasonTitle());
        }
        EncouragementReason entity = new EncouragementReason();
        entity.setEncouragementReasonId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementReasonTitle(dto.getEncouragementReasonTitle());
        entity.setEncouragementReasonIsActive(dto.getEncouragementReasonIsActive());
        return repository.save(entity);
    }

    // Update an existing EncouragementReason
    public EncouragementReason updateEncouragementReason(EncouragementReasonDTO dto) {
        EncouragementReason entity = repository.findById(dto.getEncouragementReasonId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setEncouragementReasonTitle(dto.getEncouragementReasonTitle());
        entity.setEncouragementReasonIsActive(dto.getEncouragementReasonIsActive());
        return repository.save(entity);
    }

    // Pagination with Filtering
    public Page<EncouragementReason> getEncouragementReasons(String title, Boolean isActive, int page, int size) {
        Specification<EncouragementReason> spec = Specification
                .where(EncouragementReasonSpecification.filterByTitle(title))
                .and(EncouragementReasonSpecification.filterByStatus(isActive));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete an EncouragementReason
    public void deleteEncouragementReason(String id) {
        repository.deleteById(id);
    }

    public Optional<EncouragementReason> getEncouragementReasonById(String id) {
        return repository.findById(id);
    }
}
