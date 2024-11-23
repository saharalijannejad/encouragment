package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository repository;

    // Get All with Pagination
    public Page<EncouragementType> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    // Get by ID
    public Optional<EncouragementType> getById(String id) {
        return repository.findById(id);
    }

    // Create new Encouragement Type
    public EncouragementType create(EncouragementType encouragementType) {
        return repository.save(encouragementType);
    }

    // Update Encouragement Type (Patch)
    public EncouragementType update(String id, EncouragementType encouragementType) {
        return repository.findById(id)
                .map(existing -> {
                    if (encouragementType.getTitle() != null) existing.setTitle(encouragementType.getTitle());
                    if (encouragementType.getIsActive() != null) existing.setIsActive(encouragementType.getIsActive());
                    if (encouragementType.getNatureType() != null) existing.setNatureType(encouragementType.getNatureType());

                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Encouragement Type not found"));
    }

    // Delete by ID
    public void delete(String id) {
        repository.deleteById(id);
    }
}
