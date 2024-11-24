package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.repository.QuranicSeniorityRepository;
import com.paya.EncouragementService.specification.QuranicSenioritySpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuranicSeniorityService {

    private final QuranicSeniorityRepository repository;

    @Autowired
    public QuranicSeniorityService(QuranicSeniorityRepository repository) {
        this.repository = repository;
    }

    // Create or Update Quranic Seniority
    public QuranicSeniority createOrUpdateQuranicSeniority(QuranicSeniority quranicSeniority) {
        return repository.save(quranicSeniority);
    }

    // Get all Quranic Seniorities
    public Page<QuranicSeniority> getQuranicSenioritiesWithFilters(
            String quranicSeniorityId,
            String quranicSeniorityType,
            String quranicSeniorityAmount,
            Byte quranicSeniorityMaxAmount,
            Pageable pageable) {

        return repository.findAll(
                QuranicSenioritySpecification.getFilterSpecification(
                        quranicSeniorityId,
                        quranicSeniorityType,
                        quranicSeniorityAmount,
                        quranicSeniorityMaxAmount
                ),
                pageable
        );
    }

    // Get Quranic Seniority by ID
    public Optional<QuranicSeniority> getQuranicSeniorityById(String id) {
        return repository.findById(id);
    }

    // Delete Quranic Seniority by ID
    public void deleteQuranicSeniority(String id) {
        repository.deleteById(id);
    }
}
