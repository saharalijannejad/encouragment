package com.paya.EncouragementService.service;


import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import com.paya.EncouragementService.repository.UpgradeDegreeSeniorityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * سرویس برای عملیات CRUD ارشدیت
 */
@Service
public class UpgradeDegreeSeniorityService {

    @Autowired
    private UpgradeDegreeSeniorityRepository repository;

    /**
     * دریافت همه رکوردها
     */
    public List<UpgradeDegreeSeniority> getAll() {
        return repository.findAll();
    }

    /**
     * دریافت رکورد بر اساس ID
     */
    public Optional<UpgradeDegreeSeniority> getById(String id) {
        return repository.findById(id);
    }

    /**
     * ایجاد یا بروزرسانی رکورد
     */
    public UpgradeDegreeSeniority createOrUpdate(UpgradeDegreeSeniority seniority) {
        return repository.save(seniority);
    }

    /**
     * حذف رکورد بر اساس ID
     */
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
