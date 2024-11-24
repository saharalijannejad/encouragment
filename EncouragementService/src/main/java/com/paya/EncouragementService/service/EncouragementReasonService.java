package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementReasonSpecification;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EncouragementReasonService {

    @Autowired
    private EncouragementReasonRepository repository;

    // Get All with Pagination and Filtering
    public Page<EncouragementReason> getAll(String title, Boolean isActive, Pageable pageable) {
        Specification<EncouragementReason> spec = Specification.where(EncouragementReasonSpecification.hasTitle(title))
                .and(EncouragementReasonSpecification.isActive(isActive));

        return repository.findAll(spec, pageable);
    }

    // Get by ID
    public Optional<EncouragementReason> getById(String id) {
        return repository.findById(id);
    }

    // Create
    public EncouragementReason create(EncouragementReason encouragementReason) {
        return repository.save(encouragementReason);
    }

    // Update
    public EncouragementReason update(String id, EncouragementReason encouragementReason) {
        return repository.findById(id)
                .map(existing -> {
                    if (encouragementReason.getTitle() != null) existing.setTitle(encouragementReason.getTitle());
                    if (encouragementReason.getIsActive() != null) existing.setIsActive(encouragementReason.getIsActive());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Encouragement Reason not found"));
    }

    // Delete
    public void delete(String id) {
        repository.deleteById(id);
    }
}
