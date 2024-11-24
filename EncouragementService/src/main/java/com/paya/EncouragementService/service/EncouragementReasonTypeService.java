package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementReasonTypeSpecification;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EncouragementReasonTypeService {

    private final EncouragementReasonTypeRepository repository;

    @Autowired
    public EncouragementReasonTypeService(EncouragementReasonTypeRepository repository) {
        this.repository = repository;
    }

    // Create or Update
    public EncouragementReasonType save(EncouragementReasonType encouragementReasonType) {
        return repository.save(encouragementReasonType);
    }

    // Read - Get All with Filters and Pagination
    public Page<EncouragementReasonType> getAllWithFilters(
            String reasonId, String typeId, Double maxAmount, Pageable pageable) {

        Specification<EncouragementReasonType> spec = Specification
                .where(EncouragementReasonTypeSpecification.hasField("encouragementReasonTypeEncouragementReasonId", reasonId))
                .and(EncouragementReasonTypeSpecification.hasField("encouragementReasonTypeEncouragementTypeId", typeId))
                .and(EncouragementReasonTypeSpecification.hasMaxAmount(maxAmount));

        return repository.findAll(spec, pageable);
    }

    // Read - Get By ID
    public Optional<EncouragementReasonType> getById(String id) {
        return repository.findById(id);
    }

    // Delete
    public void delete(String id) {
        repository.deleteById(id);
    }
}
