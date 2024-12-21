package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementReasonSpecification;
import com.paya.EncouragementService.dto.EncouragementReasonDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EncouragementReasonService {

    private final EncouragementReasonRepository reasonRepository;


    public Page<EncouragementReason> filter(String title, Boolean active, Pageable pageable) {
        Specification<EncouragementReason> spec = Specification.where(
                EncouragementReasonSpecification.hasTitle(title)
        ).and(EncouragementReasonSpecification.isActive(active));

        return reasonRepository.findAll(spec, pageable);
    }

    public EncouragementReason create(EncouragementReasonDTO dto) {
        reasonRepository.findByEncouragementReasonTitle(dto.getEncouragementReasonTitle())
                .ifPresent(e -> {
                    throw new IllegalArgumentException("عنوان باید تکراری نباشد!");
                });

        EncouragementReason entity = EncouragementReason.builder()
                .encouragementReasonTitle(dto.getEncouragementReasonTitle())
                .encouragementReasonIsActive(dto.getEncouragementReasonIsActive())

                .build();
        return reasonRepository.save(entity);
    }

    public EncouragementReason update(UUID id, EncouragementReasonDTO dto) {

        EncouragementReason entity = reasonRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EncouragementReason not found with ID: " + id));


        boolean isTitleSameAsBefore = entity.getEncouragementReasonTitle().equals(dto.getEncouragementReasonTitle());
        boolean isIsActiveSameAsBefore = entity.getEncouragementReasonIsActive().equals(dto.getEncouragementReasonIsActive());


        if (isTitleSameAsBefore && isIsActiveSameAsBefore) {
            throw new IllegalArgumentException("Title is duplicate and no significant change detected!");
        }


        if (!isTitleSameAsBefore) {
            reasonRepository.findByEncouragementReasonTitle(dto.getEncouragementReasonTitle())
                    .ifPresent(e -> {
                        if (!e.getEncouragementReasonId().equals(id)) {
                            throw new IllegalArgumentException("Title must be unique!");
                        }
                    });
        }


        entity.setEncouragementReasonTitle(dto.getEncouragementReasonTitle());
        entity.setEncouragementReasonIsActive(dto.getEncouragementReasonIsActive());


        return reasonRepository.save(entity);
    }


    public void delete(UUID id) {
        if (!reasonRepository.existsById(id)) {
            throw new EntityNotFoundException("EncouragementType not found with ID: " + id);
        }
        reasonRepository.deleteById(id);
    }




}
