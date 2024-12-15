package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementReviewDTO;
import com.paya.EncouragementService.entity.EncouragementReview;
import com.paya.EncouragementService.repository.EncouragementReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementReviewService {

    @Autowired
    private EncouragementReviewRepository repository;

    // Create a new EncouragementReview
   /* public EncouragementReview createEncouragementReview(EncouragementReviewDTO dto) {
        EncouragementReview entity = new EncouragementReview();
        entity.setEncouragementReviewId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementReviewEncouragementId(dto.getEncouragementReviewEncouragementId());
        entity.setEncouragementReviewRegistrarPersonnelId(dto.getEncouragementReviewRegistrarPersonnelId());
        entity.setEncouragementReviewPayingAuthorityId(dto.getEncouragementReviewPayingAuthorityId());
        entity.setEncouragementReviewEncouragementTypeId(dto.getEncouragementReviewEncouragementTypeId());
        entity.setEncouragementReviewResult(dto.getEncouragementReviewResult());
        entity.setEncouragementReviewDescription(dto.getEncouragementReviewDescription());
        entity.setEncouragementReviewCreatedAt(dto.getEncouragementReviewCreatedAt());
        entity.setEncouragementReviewAmount(dto.getEncouragementReviewAmount());
        entity.setEncouragementReviewAmountType(dto.getEncouragementReviewAmountType());
        entity.setEncouragementReviewPercentage(dto.getEncouragementReviewPercentage());
        entity.setEncouragementReviewType(dto.getEncouragementReviewType());
        entity.setEncouragementReviewUpdatedAt(dto.getEncouragementReviewUpdatedAt());
        entity.setEncouragementReviewApprovalDate(dto.getEncouragementReviewApprovalDate());
        entity.setEncouragementReviewOrganizationId(dto.getEncouragementReviewOrganizationId());
        return repository.save(entity);
    }

    // Update an existing EncouragementReview
    public EncouragementReview updateEncouragementReview(EncouragementReviewDTO dto) {
        EncouragementReview entity = repository.findById(dto.getEncouragementReviewId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setEncouragementReviewEncouragementId(dto.getEncouragementReviewEncouragementId());
        entity.setEncouragementReviewRegistrarPersonnelId(dto.getEncouragementReviewRegistrarPersonnelId());
        entity.setEncouragementReviewPayingAuthorityId(dto.getEncouragementReviewPayingAuthorityId());
        entity.setEncouragementReviewEncouragementTypeId(dto.getEncouragementReviewEncouragementTypeId());
        entity.setEncouragementReviewResult(dto.getEncouragementReviewResult());
        entity.setEncouragementReviewDescription(dto.getEncouragementReviewDescription());
        entity.setEncouragementReviewCreatedAt(dto.getEncouragementReviewCreatedAt());
        entity.setEncouragementReviewAmount(dto.getEncouragementReviewAmount());
        entity.setEncouragementReviewAmountType(dto.getEncouragementReviewAmountType());
        entity.setEncouragementReviewPercentage(dto.getEncouragementReviewPercentage());
        entity.setEncouragementReviewType(dto.getEncouragementReviewType());
        entity.setEncouragementReviewUpdatedAt(dto.getEncouragementReviewUpdatedAt());
        entity.setEncouragementReviewApprovalDate(dto.getEncouragementReviewApprovalDate());
        entity.setEncouragementReviewOrganizationId(dto.getEncouragementReviewOrganizationId());
        return repository.save(entity);
    }
*/
    // Get a specific EncouragementReview by ID
    public Optional<EncouragementReview> getEncouragementReviewById(String id) {
        return repository.findById(id);
    }

    // Delete an EncouragementReview by ID
    public void deleteEncouragementReview(String id) {
        repository.deleteById(id);
    }
}
