package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.QuranicSeniority;
import com.paya.EncouragementService.repository.QuranicSeniorityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuranicSeniorityService {

    private final QuranicSeniorityRepository repository;

    @Autowired
    public QuranicSeniorityService(QuranicSeniorityRepository repository) {
        this.repository = repository;
    }

    public List<QuranicSeniority> getAllQuranicSeniorities() {
        return repository.findAll();
    }

    public Optional<QuranicSeniority> getQuranicSeniorityById(String id) {
        return repository.findById(id);
    }

    public QuranicSeniority createOrUpdateQuranicSeniority(QuranicSeniority quranicSeniority) {
        return repository.save(quranicSeniority);
    }

    public void deleteQuranicSeniority(String id) {
        repository.deleteById(id);
    }
}
