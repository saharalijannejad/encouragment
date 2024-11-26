package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.QuranicEncouragementSpecification;
import com.paya.EncouragementService.dto.QuranicEncouragementDTO;
import com.paya.EncouragementService.entity.QuranicEncouragement;
import com.paya.EncouragementService.repository.QuranicEncouragementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.UUID;

@Service
public class QuranicEncouragementService {

    @Autowired
    private QuranicEncouragementRepository repository;

    // Create a new QuranicEncouragement
    public QuranicEncouragement createQuranicEncouragement(QuranicEncouragementDTO dto) {
        QuranicEncouragement entity = new QuranicEncouragement();
        entity.setQuranicEncouragementId(UUID.randomUUID().toString().replace("-", ""));
        entity.setQuranicSeniorityId(dto.getQuranicSeniorityId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setRelatedPersonnelId(dto.getRelatedPersonnelId());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setAmount(dto.getAmount());
        entity.setUpdatedAt(dto.getUpdatedAt());
        return repository.save(entity);
    }

    // Update an existing QuranicEncouragement
    public QuranicEncouragement updateQuranicEncouragement(QuranicEncouragementDTO dto) {
        QuranicEncouragement entity = repository.findById(dto.getQuranicEncouragementId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setQuranicSeniorityId(dto.getQuranicSeniorityId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setRelatedPersonnelId(dto.getRelatedPersonnelId());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setAmount(dto.getAmount());
        entity.setUpdatedAt(dto.getUpdatedAt());
        return repository.save(entity);
    }

    // Pagination with Filtering
    public Page<QuranicEncouragement> getQuranicEncouragements(String seniorityId, String registrarId, String relatedPersonnelId, Integer amount, java.sql.Date createdAt, int page, int size) {
        Specification<QuranicEncouragement> spec = Specification
                .where(QuranicEncouragementSpecification.filterBySeniorityId(seniorityId))
                .and(QuranicEncouragementSpecification.filterByRegistrarId(registrarId))
                .and(QuranicEncouragementSpecification.filterByRelatedPersonnelId(relatedPersonnelId))
                .and(QuranicEncouragementSpecification.filterByAmount(amount))
                .and(QuranicEncouragementSpecification.filterByCreatedAt(createdAt));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete a QuranicEncouragement
    public void deleteQuranicEncouragement(String id) {
        repository.deleteById(id);
    }

    public Optional<QuranicEncouragement> getQuranicEncouragementById(String id) {
        return repository.findById(id);
    }
}
