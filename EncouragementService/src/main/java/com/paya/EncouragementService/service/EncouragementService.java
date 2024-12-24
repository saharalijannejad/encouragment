package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementCreateRequestSpecial;
import com.paya.EncouragementService.dto.EncouragementDTO;
import com.paya.EncouragementService.dto.EncouragementReasonTypeDetailDTO;
import com.paya.EncouragementService.dto.EncouragementSpecialDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import com.paya.EncouragementService.repository.EncouragementRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EncouragementService {

    private final EncouragementRepository encouragementRepository;
    private final EncouragementReasonTypeRepository encouragementReasonTypeRepository;

    // GET Method: Fetch All Encouragements

 /////////////
 public List<EncouragementDTO> getAllEncouragements(List<UUID> relatedPersonnelIds, UUID registrarPersonnelId) {
     List<Encouragement> encouragements;

     if (relatedPersonnelIds != null && registrarPersonnelId != null) {
         encouragements = encouragementRepository.findByEncouragementRelatedPersonnelIdInAndEncouragementRegistrarPersonnelId(
                 relatedPersonnelIds, registrarPersonnelId);
     } else if (relatedPersonnelIds != null) {
         encouragements = encouragementRepository.findByEncouragementRelatedPersonnelIdIn(relatedPersonnelIds);
     } else if (registrarPersonnelId != null) {
         encouragements = encouragementRepository.findByEncouragementRegistrarPersonnelId(registrarPersonnelId);
     } else {
         encouragements = encouragementRepository.findAll();
     }

     // تبدیل به DTO
     return encouragements.stream()
             .map(this::convertToEncouragementDTO)
             .collect(Collectors.toList());
 }

    private EncouragementDTO convertToEncouragementDTO(Encouragement encouragement) {
        EncouragementDTO dto = new EncouragementDTO();
        dto.setEncouragementId(encouragement.getEncouragementId());
        dto.setEncouragementRelatedPersonnelIds(List.of(encouragement.getEncouragementRelatedPersonnelId()));
        dto.setEncouragementRegistrarPersonnelId(encouragement.getEncouragementRegistrarPersonnelId());
        dto.setEncouragementApproverPersonnelId(encouragement.getEncouragementApproverPersonnelId());
        dto.setEncouragementReasonTypeId(encouragement.getEncouragementReasonTypeId());
        dto.setEncouragementNumber(encouragement.getEncouragementNumber());
        dto.setEncouragementAmount(encouragement.getEncouragementAmount());
        dto.setEncouragementAmountType(encouragement.getEncouragementAmountType());
        dto.setEncouragementDescription(encouragement.getEncouragementDescription());
        dto.setEncouragementStatus(encouragement.getEncouragementStatus());
        dto.setEncouragementApprovedAt(encouragement.getEncouragementApprovedAt());
        dto.setEncouragementCreatedAt(encouragement.getEncouragementCreatedAt());

        // دریافت جزئیات از فیلد reasonTypeId
        EncouragementReasonTypeDetailDTO reasonTypeDetails = fetchReasonTypeDetails(encouragement.getEncouragementReasonTypeId());

        // اضافه کردن جزئیات به DTO
        dto.setEncouragementReasonId(reasonTypeDetails.getEncouragementReasonId());  // reasonId
        dto.setEncouragementTypeId(reasonTypeDetails.getEncouragementTypeId());      // typeId
        dto.setEncouragementReasonTitle(reasonTypeDetails.getEncouragementReasonTitle());
        dto.setEncouragementTypeTitle(reasonTypeDetails.getEncouragementTypeTitle());
        dto.setMaxAmount(reasonTypeDetails.getMaxAmount());
        dto.setMaxDuration(reasonTypeDetails.getMaxDuration());
        dto.setDurationType(reasonTypeDetails.getDurationType());

        return dto;
    }

    // متد برای دریافت جزئیات reasonType از دیتابیس
    private EncouragementReasonTypeDetailDTO fetchReasonTypeDetails(UUID reasonTypeId) {
        return encouragementReasonTypeRepository.findReasonTypeDetailsById(reasonTypeId)
                .orElseThrow(() -> new EntityNotFoundException("Details not found for reasonTypeId: " + reasonTypeId));
    }

    /////////


    public List<Encouragement> createEncouragement(EncouragementCreateRequestSpecial request) {
        List<Encouragement> encouragements = new ArrayList<>();

        // جستجو برای نوع و دلیل تشویق
        UUID reasonTypeId = findReasonTypeId(request.getReasonId(), request.getType().getTypeId());

        // برای هر پرسنل تشویق جدید بساز
        for (UUID relatedPersonnelId : request.getEncouragementRelatedPersonnelIds()) {
            Encouragement encouragement = new Encouragement();
            encouragement.setEncouragementId(UUID.randomUUID());
            encouragement.setEncouragementRelatedPersonnelId(relatedPersonnelId);
            encouragement.setEncouragementRegistrarPersonnelId(request.getEncouragementRegistrarPersonnelId());
            encouragement.setEncouragementReasonTypeId(reasonTypeId);
            encouragement.setEncouragementDescription(request.getDescription());

            // بررسی و تنظیم مقدار amount
            Long amount = request.getAmount() != null ? request.getAmount().longValue() : 0L;  // اگر amount null بود مقدار پیش‌فرض 0L
            encouragement.setEncouragementAmount(amount);

            // بررسی و تنظیم مقدار amountType
            Integer amountType = request.getAmountType() != null ? request.getAmountType() : 0;  // اگر amountType null بود مقدار پیش‌فرض 0
            encouragement.setEncouragementAmountType(amountType);

            // بررسی و تنظیم وضعیت تشویق
            Integer status = request.getStatus() != null ? request.getStatus() : 0;  // وضعیت پیش‌فرض 0 (برای وضعیت‌های دیگر می‌توانید تغییر دهید)
            encouragement.setEncouragementStatus(status);

            encouragement.setEncouragementCreatedAt(LocalDate.now());
            encouragement.setEncouragementNumber(generateEncouragementNumber());

            encouragements.add(encouragement);
        }

        // ذخیره تمامی رکوردها در دیتابیس
        return encouragementRepository.saveAll(encouragements);
    }


    private UUID findReasonTypeId(UUID reasonId, UUID typeId) {
        // جستجو در جدول tbl_encouragement_reason_type برای یافتن نوع و دلیل
        Optional<EncouragementReasonType> reasonType = encouragementReasonTypeRepository.findByEncouragementReasonIdAndEncouragementTypeId(reasonId, typeId);
        if (reasonType.isPresent()) {
            return reasonType.get().getEncouragementReasonTypeId();
        } else {
            // ثبت خطای دقیق‌تر برای راحتی پیگیری مشکل
            throw new RuntimeException("Reason Type not found for Reason ID: " + reasonId + " and Type ID: " + typeId);
        }
    }

    private String generateEncouragementNumber() {
        // تولید شماره تصادفی برای تشویق (15 رقم)
        return String.format("%015d", new Random().nextInt(1000000000));
    }



    public Encouragement updateEncouragement(UUID id, EncouragementCreateRequestSpecial request) {
        // جستجو برای یافتن رکورد تشویق
        Encouragement encouragement = encouragementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Encouragement not found"));

        // جستجو برای نوع و دلیل تشویق
        UUID reasonTypeId = findReasonTypeId(request.getReasonId(), request.getType().getTypeId());

        // به‌روز رسانی فیلدها
        encouragement.setEncouragementRegistrarPersonnelId(request.getEncouragementRegistrarPersonnelId());
        encouragement.setEncouragementReasonTypeId(reasonTypeId);
        encouragement.setEncouragementDescription(request.getDescription());

        // به‌روز رسانی مقدار amount
        Long amount = request.getAmount() != null ? request.getAmount().longValue() : 0L; // مقدار پیش‌فرض 0L
        encouragement.setEncouragementAmount(amount);

        // به‌روز رسانی نوع amountType
        Integer amountType = request.getAmountType() != null ? request.getAmountType() : 0; // مقدار پیش‌فرض 0
        encouragement.setEncouragementAmountType(amountType);

        // به‌روز رسانی وضعیت تشویق
        Integer status = request.getStatus() != null ? request.getStatus() : 0;  // وضعیت پیش‌فرض 0
        encouragement.setEncouragementStatus(status);

        // ذخیره تغییرات در دیتابیس
        return encouragementRepository.save(encouragement);
    }





    // DELETE Method: Remove Encouragement by ID
    public void deleteEncouragement(UUID id) {
        if (!encouragementRepository.existsById(id)) {
            throw new EntityNotFoundException("Encouragement not found");
        }
        encouragementRepository.deleteById(id);
    }
}
