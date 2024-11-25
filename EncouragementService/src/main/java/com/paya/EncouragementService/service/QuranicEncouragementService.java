package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.QuranicEncouragementSpecification;
import com.paya.EncouragementService.entity.QuranicEncouragement;
import com.paya.EncouragementService.repository.QuranicEncouragementRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
public class QuranicEncouragementService {

    @Autowired
    private QuranicEncouragementRepository repository;

    // Create or Update QuranicEncouragement
    public QuranicEncouragement createOrUpdate(QuranicEncouragement encouragement) {
        encouragement.setUpdatedAt(LocalDateTime.now()); // Set updated time
        return repository.save(encouragement);
    }

    // Get QuranicEncouragement by ID
    public Optional<QuranicEncouragement> getById(String id) {
        return repository.findById(id);
    }

    // Get all QuranicEncouragements with filters and pagination
    public Page<QuranicEncouragement> getFilteredEncouragements(String quranicEncouragementId, String quranicSeniorityId,
                                                                String registrarPersonnelId, String relatedPersonnelId,
                                                                Byte amount, LocalDateTime createdAt, LocalDateTime updatedAt,
                                                                int page, int size) {

        Specification<QuranicEncouragement> spec = Specification
                .where(QuranicEncouragementSpecification.hasQuranicEncouragementId(quranicEncouragementId))
                .and(QuranicEncouragementSpecification.hasQuranicSeniorityId(quranicSeniorityId))
                .and(QuranicEncouragementSpecification.hasRegistrarPersonnelId(registrarPersonnelId))
                .and(QuranicEncouragementSpecification.hasRelatedPersonnelId(relatedPersonnelId))
                .and(QuranicEncouragementSpecification.hasAmount(amount))
                .and(QuranicEncouragementSpecification.hasCreatedAt(createdAt))
                .and(QuranicEncouragementSpecification.hasUpdatedAt(updatedAt));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    // Delete QuranicEncouragement by ID
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
