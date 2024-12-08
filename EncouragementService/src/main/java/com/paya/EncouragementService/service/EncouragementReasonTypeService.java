package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.*;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EncouragementReasonTypeService {

    @Autowired
    private EncouragementReasonTypeRepository reasonTypeRepository;
    @Autowired
    private EncouragementReasonRepository reasonrepository;
    @Autowired
    private EncouragementTypeRepository typerepository;

    public List<ResultDTO> getResults() {
        // دریافت تمام دلایل
        List<EncouragementReason> reasons = reasonrepository.findAll();

        // دریافت تمام دلایل-نوع‌ها
        List<EncouragementReasonType> reasonTypes = reasonTypeRepository.findAll();

        // دریافت تمام نوع‌ها
        Map<UUID, EncouragementType> typeMap = typerepository.findAll().stream()
                .collect(Collectors.toMap(EncouragementType::getEncouragementTypeId, types -> types));

        // ساخت خروجی نهایی
        return reasons.stream()
                .map(reason -> {
                    ResultDTO resultDTO = new ResultDTO();

                    // تنظیم Reason
                    ReasonDTO reasonDTO = new ReasonDTO();
                    reasonDTO.setReasonId(reason.getEncouragementReasonId());
                    reasonDTO.setReasonTitle(reason.getEncouragementReasonTitle());
                    resultDTO.setReason(reasonDTO);

                    // دریافت تمام Type‌های مرتبط با این Reason
                    List<TypeDTO> typeList = reasonTypes.stream()
                            .filter(rt -> rt.getEncouragementReasonId() != null && rt.getEncouragementReasonId().equals(reason.getEncouragementReasonId()))
                            .map(rt -> {
                                // بررسی null بودن typeMap.get(rt.getEncouragementTypeId())
                                EncouragementType type = typeMap.get(rt.getEncouragementTypeId());

                                // اگر نوع مرتبط پیدا نشد، این بخش را نادیده می‌گیریم
                                if (type == null) {
                                    return null;
                                }

                                TypeDTO typeDTO = new TypeDTO();
                                typeDTO.setTypeId(type.getEncouragementTypeId());
                                typeDTO.setTypeTitle(type.getEncouragementTypeTitle());
                                typeDTO.setMaxAmount(rt.getMaxAmount());
                                typeDTO.setMaxDuration(rt.getMaxDuration());
                                typeDTO.setDurationType(rt.getDurationType());
                                return typeDTO;
                            })
                            .filter(Objects::nonNull) // حذف مقدار null از لیست
                            .collect(Collectors.toList());

                    // اگر هیچ Type‌ای برای این Reason وجود نداشت، آن را نادیده می‌گیریم
                    if (typeList.isEmpty()) {
                        return null;
                    }

                    resultDTO.setTypes(typeList);
                    return resultDTO;
                })
                .filter(Objects::nonNull) // حذف رکوردهایی که هیچ Type‌ای ندارند
                .collect(Collectors.toList());
    }


    /////////////
    // تبدیل DTO به Entity
    public EncouragementReasonType toEntity(EncouragementReasonTypeDTO dto) {
        EncouragementReasonType entity = new EncouragementReasonType();
        if (dto.getReasonTypeId() == null) {
            entity.setEncouragementReasonTypeId(UUID.randomUUID()); // اطمینان از ایجاد یک ID جدید برای رکوردهای جدید
        } else {
            entity.setEncouragementReasonTypeId(dto.getReasonTypeId()); // استفاده از ID موجود برای بروزرسانی
        }
        entity.setEncouragementReasonId(dto.getReasonId());
        entity.setEncouragementTypeId(dto.getTypeId());
        entity.setMaxAmount(dto.getMaxAmount());
        entity.setMaxDuration(dto.getMaxDuration());
        entity.setDurationType(dto.getDurationType());
        return entity;
    }


    // سرویس برای پردازش درخواست
    public ResponseDTO processEncouragementRequest(EncouragementRequestDTO requestDTO) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setReasonId(requestDTO.getReasonId());

        List<EncouragementReasonTypeDTO> typesToAddOrUpdate = requestDTO.getTypesToAddOrUpdate().stream()
                .map(type -> {
                    EncouragementReasonTypeDTO dto = new EncouragementReasonTypeDTO();
                    if (type.getReasonTypeId() == null) {
                        dto.setReasonTypeId(UUID.randomUUID());  // برای حالت ایجاد
                    } else {
                        dto.setReasonTypeId(type.getReasonTypeId());  // برای بروز رسانی
                    }
                    dto.setReasonId(requestDTO.getReasonId());  // تنظیم reasonId از درخواست
                    dto.setTypeId(type.getTypeId());
                    dto.setMaxAmount(type.getMaxAmount());
                    dto.setMaxDuration(type.getMaxDuration());
                    dto.setDurationType(type.getDurationType());

                    // تبدیل DTO به Entity و ذخیره در پایگاه داده
                    EncouragementReasonType entity = toEntity(dto);
                    reasonTypeRepository.save(entity);  // ذخیره یا بروز رسانی داده‌ها

                    return dto;
                }).collect(Collectors.toList());

        responseDTO.setTypesToAddOrUpdate(typesToAddOrUpdate);

        // حذف رکوردها (در صورت وجود)
        if (requestDTO.getDeleteTheseTypes() != null && !requestDTO.getDeleteTheseTypes().isEmpty()) {
            // فقط اگر لیست معتبر باشد حذف انجام می‌شود
            requestDTO.getDeleteTheseTypes().forEach(typeId -> {
                if (typeId != null) {  // اطمینان از اینکه شناسه معتبر است
                    reasonTypeRepository.deleteById(typeId);  // حذف رکورد بر اساس ID
                }
            });
        }

        responseDTO.setDeleteTheseTypes(requestDTO.getDeleteTheseTypes());

        return responseDTO;
    }

    ///////////////


}
