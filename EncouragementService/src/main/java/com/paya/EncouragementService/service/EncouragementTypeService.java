package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j  // اینجا برای استفاده از log
public class EncouragementTypeService {

    @Autowired
    private EncouragementTypeRepository encouragementTypeRepository;

    // برای ایجاد یا به‌روزرسانی
    public EncouragementType createOrUpdateEncouragementType(EncouragementTypeDTO encouragementTypeDTO) {
        try {
            EncouragementType encouragementType;

            if (encouragementTypeDTO.getEncouragementTypeId() == null) {
                // اگر ID وجود ندارد، یعنی می‌خواهیم رکورد جدید ایجاد کنیم
                encouragementType = new EncouragementType(
                        null,  // برای رکورد جدید، ID را null می‌گذاریم تا دیتابیس خودش ID جدید بسازد
                        encouragementTypeDTO.getEncouragementTypeTitle(),
                        encouragementTypeDTO.isEncouragementTypeIsActive(),
                        encouragementTypeDTO.getEncouragementTypeNatureType()
                );
                log.info("Creating new EncouragementType with title: {}", encouragementTypeDTO.getEncouragementTypeTitle());
            } else {
                // اگر ID وجود دارد، یعنی می‌خواهیم رکورد موجود را به‌روزرسانی کنیم
                encouragementType = encouragementTypeRepository.findById(encouragementTypeDTO.getEncouragementTypeId())
                        .orElseThrow(() -> {
                            String errorMsg = "EncouragementType with ID " + encouragementTypeDTO.getEncouragementTypeId() + " not found";
                            log.error(errorMsg);
                            return new IllegalArgumentException(errorMsg);
                        });

                // به‌روزرسانی مقادیر رکورد
                encouragementType.setEncouragementTypeTitle(encouragementTypeDTO.getEncouragementTypeTitle());
                encouragementType.setEncouragementTypeIsActive(encouragementTypeDTO.isEncouragementTypeIsActive());
                encouragementType.setEncouragementTypeNatureType(encouragementTypeDTO.getEncouragementTypeNatureType());

                log.info("Updating EncouragementType with ID: {}", encouragementTypeDTO.getEncouragementTypeId());
            }

            // ذخیره رکورد (ایجاد یا به‌روزرسانی)
            return encouragementTypeRepository.save(encouragementType);
        } catch (Exception e) {
            log.error("Error while creating or updating encouragement type", e);
            throw new RuntimeException("Error while creating or updating encouragement type", e);
        }
    }

    // برای دریافت تمام داده‌ها با پشتیبانی از pagination
    public Page<EncouragementType> getAllEncouragementTypes(Pageable pageable) {
        return encouragementTypeRepository.findAll(pageable);
    }

    // برای دریافت یک داده خاص با id
    public EncouragementType getEncouragementTypeById(String id) {
        return encouragementTypeRepository.findById(id).orElse(null);
    }

    // برای حذف یک داده
    public void deleteEncouragementType(String id) {
        encouragementTypeRepository.deleteById(id);
    }
}
