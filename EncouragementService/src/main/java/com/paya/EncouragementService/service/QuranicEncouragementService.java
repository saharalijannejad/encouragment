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


    public QuranicEncouragement createQuranicEncouragement(QuranicEncouragementDTO dto) {
        QuranicEncouragement entity = new QuranicEncouragement();

        // فیلدهای دیگر از DTO به موجودیت منتقل می‌شوند
        entity.setQuranicSeniorityId(dto.getQuranicSeniorityId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setRelatedPersonnelId(dto.getRelatedPersonnelId());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setAmount(dto.getAmount());
        entity.setUpdatedAt(dto.getUpdatedAt());

        // ذخیره موجودیت و برگشت آن
        return repository.save(entity);
    }

    public QuranicEncouragement updateQuranicEncouragement(QuranicEncouragementDTO dto) {
        // یافتن موجودیت با شناسه داده شده
        QuranicEncouragement entity = repository.findById(dto.getQuranicEncouragementId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));

        // فیلدهای جدید را از DTO به موجودیت اختصاص می‌دهیم
        entity.setQuranicSeniorityId(dto.getQuranicSeniorityId());
        entity.setRegistrarPersonnelId(dto.getRegistrarPersonnelId());
        entity.setRelatedPersonnelId(dto.getRelatedPersonnelId());
        entity.setCreatedAt(dto.getCreatedAt());  // توجه: معمولاً این تاریخ ثابت نیست و به روزرسانی نمی‌شود
        entity.setAmount(dto.getAmount());
        entity.setUpdatedAt(dto.getUpdatedAt());  // به روزرسانی تاریخ آپدیت

        // ذخیره موجودیت بروزرسانی شده و برگشت آن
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
    public void deleteQuranicEncouragement(UUID id) {
        repository.deleteById(id);
    }

    public Optional<QuranicEncouragement> getQuranicEncouragementById(UUID id) {
        return repository.findById(id);
    }
}
