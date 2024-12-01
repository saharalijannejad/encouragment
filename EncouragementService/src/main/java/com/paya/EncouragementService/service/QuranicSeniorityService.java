package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.QuranicSeniorityDTO;
import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.repository.QuranicSeniorityRepository;
import com.paya.EncouragementService.Specification.QuranicSenioritySpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class QuranicSeniorityService {

    @Autowired
    private QuranicSeniorityRepository repository;

    // متغیر global برای حداکثر میزان ارشدیت
    private static int MAX_SENIORITY = 48;

    // متد برای دریافت مقدار ارشدیت حداکثر
    public int getMaxSeniority() {
        return MAX_SENIORITY;
    }

    // متد برای بروزرسانی مقدار ارشدیت حداکثر
    public void updateMaxSeniority(int newMaxSeniority) {
        MAX_SENIORITY = newMaxSeniority;
    }

    public QuranicSeniority createQuranicSeniority(QuranicSeniorityDTO dto) {
        QuranicSeniority entity = new QuranicSeniority();
        entity.setQuranicSeniorityId(UUID.randomUUID().toString().replace("-", ""));
        entity.setQuranicSeniorityType(dto.getQuranicSeniorityType());
        entity.setQuranicSeniorityAmount(dto.getQuranicSeniorityAmount());
        entity.setQuranicSeniorityMaxAmount(dto.getQuranicSeniorityMaxAmount());
        entity.setQuranicSeniorityIsActive(dto.getQuranicSeniorityIsActive());
        return repository.save(entity);
    }

    public QuranicSeniority updateQuranicSeniority(QuranicSeniorityDTO dto) {
        QuranicSeniority entity = repository.findById(dto.getQuranicSeniorityId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));
        entity.setQuranicSeniorityType(dto.getQuranicSeniorityType());
        entity.setQuranicSeniorityAmount(dto.getQuranicSeniorityAmount());
        entity.setQuranicSeniorityMaxAmount(dto.getQuranicSeniorityMaxAmount());
        entity.setQuranicSeniorityIsActive(dto.getQuranicSeniorityIsActive());
        return repository.save(entity);
    }

    public Page<QuranicSeniority> getQuranicSeniorities(String type, String amount, Integer maxAmount, Boolean isActive, int page, int size) {
        Specification<QuranicSeniority> spec = Specification
                .where(QuranicSenioritySpecification.filterByType(type))
                .and(QuranicSenioritySpecification.filterByAmount(amount))
                .and(QuranicSenioritySpecification.filterByMaxAmount(maxAmount))
                .and(QuranicSenioritySpecification.filterByStatus(isActive));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteQuranicSeniority(String id) {
        repository.deleteById(id);
    }

    public Optional<QuranicSeniority> getQuranicSeniorityById(String id) {
        return repository.findById(id);
    }
}
