package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementReviewSpecification;
import com.paya.EncouragementService.dto.EncouragementReviewDTO;
import com.paya.EncouragementService.entity.EncouragementReview;
import com.paya.EncouragementService.repository.EncouragementReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class EncouragementReviewService {

    @Autowired
    private EncouragementReviewRepository repository;

    public EncouragementReview createReview(EncouragementReviewDTO dto) {
        EncouragementReview entity = new EncouragementReview();
        entity.setId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementId(dto.getEncouragementId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setPayingAuthorityId(dto.getPayingAuthorityId());
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setResult(dto.getResult());
        entity.setDescription(dto.getDescription());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setAmount(dto.getAmount());
        entity.setAmountType(dto.getAmountType());
        entity.setPercentage(dto.getPercentage());
        entity.setReviewType(dto.getReviewType());
        entity.setUpdatedAt(dto.getUpdatedAt());
        return repository.save(entity);
    }

    public EncouragementReview updateReview(EncouragementReviewDTO dto) {
        EncouragementReview entity = repository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Review not found"));
        entity.setEncouragementId(dto.getEncouragementId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setPayingAuthorityId(dto.getPayingAuthorityId());
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setResult(dto.getResult());
        entity.setDescription(dto.getDescription());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setAmount(dto.getAmount());
        entity.setAmountType(dto.getAmountType());
        entity.setPercentage(dto.getPercentage());
        entity.setReviewType(dto.getReviewType());
        entity.setUpdatedAt(dto.getUpdatedAt());
        return repository.save(entity);
    }

    public void deleteReview(String id) {
        repository.deleteById(id);
    }

    public Optional<EncouragementReview> getReviewById(String id) {
        return repository.findById(id);
    }

    public Page<EncouragementReview> filterReviews(String registrarId, Integer result, String date, int page, int size) {
        Specification<EncouragementReview> spec = Specification
                .where(EncouragementReviewSpecification.filterByRegistrar(registrarId))
                .and(EncouragementReviewSpecification.filterByResult(result))
                .and(EncouragementReviewSpecification.filterByDate(date));
        return repository.findAll(spec, PageRequest.of(page, size));
    }
}
