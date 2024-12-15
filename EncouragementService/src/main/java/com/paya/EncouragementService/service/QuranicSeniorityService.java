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
        // شناسه به صورت خودکار توسط پایگاه داده ایجاد می‌شود، نیازی به تنظیم دستی آن نیست
        entity.setQuranicSeniorityType(dto.getQuranicSeniorityType());
        entity.setQuranicSeniorityAmount(dto.getQuranicSeniorityAmount());
        entity.setQuranicSeniorityMaxAmount(dto.getQuranicSeniorityMaxAmount());
        entity.setQuranicSeniorityIsActive(dto.getQuranicSeniorityIsActive() != null ? dto.getQuranicSeniorityIsActive() : true); // مقدار پیش‌فرض true اگر مقدار null باشد
        return repository.save(entity);
    }

    public QuranicSeniority updateQuranicSeniority(QuranicSeniorityDTO dto) {
        QuranicSeniority entity = repository.findById(dto.getQuranicSeniorityId())
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));

        // بروزرسانی فیلدها
        entity.setQuranicSeniorityType(dto.getQuranicSeniorityType());
        entity.setQuranicSeniorityAmount(dto.getQuranicSeniorityAmount());
        entity.setQuranicSeniorityMaxAmount(dto.getQuranicSeniorityMaxAmount());
        // فقط در صورتی که مقدار فعال بودن مشخص باشد، بروزرسانی می‌شود.
        entity.setQuranicSeniorityIsActive(dto.getQuranicSeniorityIsActive() != null ? dto.getQuranicSeniorityIsActive() : entity.getQuranicSeniorityIsActive());

        return repository.save(entity); // ذخیره تغییرات
    }

    public Page<QuranicSeniority> getQuranicSeniorities(String type, String amount, Integer maxAmount, Boolean isActive, int page, int size) {
        Specification<QuranicSeniority> spec = Specification
                .where(QuranicSenioritySpecification.filterByType(type))
                .and(QuranicSenioritySpecification.filterByAmount(amount))
                .and(QuranicSenioritySpecification.filterByMaxAmount(maxAmount))
                .and(QuranicSenioritySpecification.filterByStatus(isActive));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteQuranicSeniority(UUID id) {
        repository.deleteById(id);
    }

    public Optional<QuranicSeniority> getQuranicSeniorityById(UUID id) {
        return repository.findById(id);
    }
}
