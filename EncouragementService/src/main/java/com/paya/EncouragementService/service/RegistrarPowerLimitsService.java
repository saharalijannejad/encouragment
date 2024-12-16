package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.*;
import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.repository.RegistrarPowerLimitsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class RegistrarPowerLimitsService {

    @Autowired
    private RegistrarPowerLimitsRepository repository;

    public PowerLimitsResultDTO getRegistrarPowerLimits(UUID gradeId, UUID positionId) {
        // جستجو در دیتابیس بر اساس gradeId و positionId
        List<RegistrarPowerLimits> registrarPowerLimitsList = repository.findByGradeIdAndJobPositionId(gradeId, positionId);

        if (registrarPowerLimitsList.isEmpty()) {
            // اگر رکوردی پیدا نشد، یک لیست خالی باز می‌گردانیم به جای پرتاب استثنا
            return new PowerLimitsResultDTO();
        }

        // ساختن نتیجه خروجی
        PowerLimitsResultDTO resultDTO = new PowerLimitsResultDTO();

        // پر کردن عنوان‌های grade و position از ورودی‌ها (اگر این اطلاعات از سیستم دیگری باید بیاید، باید آن‌ها را از API یا سیستم‌های دیگر بگیرید)
        resultDTO.setGrade(new GradeDTO(gradeId, "Grade Title Placeholder"));  // جایگزین کردن با عنوان واقعی از منابع خارجی
        resultDTO.setPosition(new PositionDTO(positionId, "Position Title Placeholder"));  // جایگزین کردن با عنوان واقعی از منابع خارجی
        resultDTO.setTypes(new ArrayList<>());

        // اضافه کردن power types به نتیجه
        for (RegistrarPowerLimits limit : registrarPowerLimitsList) {
            PowerTypeDTO powerTypeDTO = new PowerTypeDTO();
            powerTypeDTO.setTypeId(limit.getEncouragementTypeId());

            // تبدیل Long به BigDecimal
            powerTypeDTO.setMaxAmount(BigDecimal.valueOf(limit.getMaxAmount()));
            powerTypeDTO.setMaxDuration(limit.getMaxDuration());
            powerTypeDTO.setDurationType(String.valueOf(limit.getDurationType())); // تبدیل عدد به نوع رشته‌ای

            resultDTO.getTypes().add(powerTypeDTO);
        }

        return resultDTO;
    }


    public PowerLimitsResultDTO updateRegistrarPowerLimits(PowerLimitsRequestDTO requestDTO) {
        UUID gradeId = requestDTO.getGradeId();
        UUID positionId = requestDTO.getPositionId();

        // ابتدا باید چک کنیم که آیا رکوردی با این شناسه‌ها داریم یا نه
        List<RegistrarPowerLimits> registrarPowerLimitsList = repository.findByGradeIdAndJobPositionId(gradeId, positionId);

        // اگر رکوردی پیدا نشد، یک رکورد جدید با مقادیر gradeId و positionId ایجاد می‌کنیم
        if (registrarPowerLimitsList.isEmpty()) {
            registrarPowerLimitsList = new ArrayList<>();
        }

        // حذف power types
        for (UUID typeId : requestDTO.getDeleteTheseTypes()) {
            repository.deleteByEncouragementTypeId(typeId);
        }

        // اضافه یا به روز رسانی power types
        for (PowerTypeDTO typeDTO : requestDTO.getTypesToAddOrUpdate()) {
            // جستجو برای پیدا کردن رکورد موجود
            RegistrarPowerLimits existingRecord = registrarPowerLimitsList.stream()
                    .filter(r -> r.getEncouragementTypeId().equals(typeDTO.getTypeId()))
                    .findFirst()
                    .orElse(null);

            if (existingRecord != null) {
                // اگر رکورد قبلاً وجود دارد، باید به روز رسانی شود
                existingRecord.setMaxAmount(typeDTO.getMaxAmount().longValue());
                existingRecord.setMaxDuration(typeDTO.getMaxDuration());
                existingRecord.setDurationType(Integer.valueOf(typeDTO.getDurationType()));
                repository.save(existingRecord);
            } else {
                // اگر رکورد وجود ندارد، یک رکورد جدید اضافه می‌شود
                RegistrarPowerLimits newRecord = new RegistrarPowerLimits();
                newRecord.setGradeId(gradeId);  // دریافت شده از فرانت‌اند
                newRecord.setJobPositionId(positionId);  // دریافت شده از فرانت‌اند
                newRecord.setEncouragementTypeId(typeDTO.getTypeId());
                newRecord.setMaxAmount(typeDTO.getMaxAmount().longValue());
                newRecord.setMaxDuration(typeDTO.getMaxDuration());
                newRecord.setDurationType(Integer.valueOf(typeDTO.getDurationType()));
                repository.save(newRecord);
            }
        }

        // برگرداندن نتیجه به روز شده
        return getRegistrarPowerLimits(gradeId, positionId);
    }

}
