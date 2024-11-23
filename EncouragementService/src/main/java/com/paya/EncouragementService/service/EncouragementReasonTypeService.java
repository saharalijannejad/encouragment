package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EncouragementReasonTypeService {

    private final EncouragementReasonTypeRepository repository;

    @Autowired
    public EncouragementReasonTypeService(EncouragementReasonTypeRepository repository) {
        this.repository = repository;
    }

    // پیدا کردن همه موارد
    public List<EncouragementReasonType> getAll() {
        return repository.findAll();
    }

    // پیدا کردن یک مورد بر اساس ID
    public Optional<EncouragementReasonType> getById(String id) {
        return repository.findById(id);
    }

    // ذخیره یک مورد جدید یا آپدیت
    public EncouragementReasonType save(EncouragementReasonType encouragementReasonType) {
        return repository.save(encouragementReasonType);
    }

    // حذف یک مورد
    public void delete(String id) {
        repository.deleteById(id);
    }
}
