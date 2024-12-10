package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.EncouragementReasonTypeSpecification;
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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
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

    private void checkForDuplicateType(UUID reasonId, UUID typeId, UUID reasonTypeId) {
        // چک کردن عدم وجود null برای شناسه‌ها
        if (typeId == null || reasonId == null) {
            throw new IllegalArgumentException("reasonId and typeId must not be null.");
        }

        boolean exists;
        if (reasonTypeId == null) {
            exists = reasonTypeRepository.existsByEncouragementReasonIdAndEncouragementTypeId(reasonId, typeId);
        } else {
            exists = reasonTypeRepository.existsByEncouragementReasonIdAndEncouragementTypeIdAndEncouragementReasonTypeIdNot(reasonId, typeId, reasonTypeId);
        }

        if (exists) {
            throw new IllegalArgumentException("Duplicate typeId: " + typeId + " for reasonId: " + reasonId);
        }
    }

    private void updateEntityFields(EncouragementReasonType entity, EncouragementReasonTypeDTO dto) {
        if (entity == null || dto == null) {
            throw new IllegalArgumentException("Entity or DTO must not be null.");
        }

        entity.setEncouragementReasonId(dto.getReasonId());
        entity.setEncouragementTypeId(dto.getTypeId());
        entity.setMaxAmount(dto.getMaxAmount() != null ? dto.getMaxAmount() : BigDecimal.ZERO);
        entity.setMaxDuration(dto.getMaxDuration() != null ? dto.getMaxDuration() : 0);
        entity.setDurationType(dto.getDurationType() != null ? dto.getDurationType().trim() : "");
    }

    public void deleteReasonType(UUID reasonId, UUID typeId) {
        Optional<EncouragementReasonType> optionalReasonType =
                reasonTypeRepository.findByEncouragementReasonIdAndEncouragementTypeId(reasonId, typeId);

        if (optionalReasonType.isEmpty()) {
            throw new IllegalArgumentException("Record not found for reasonId: " + reasonId + " and typeId: " + typeId);
        }

        reasonTypeRepository.delete(optionalReasonType.get());
    }

    public EncouragementReasonType toEntity(EncouragementReasonTypeDTO dto) {
        checkForDuplicateType(dto.getReasonId(), dto.getTypeId(), dto.getReasonTypeId());

        EncouragementReasonType entity;

        if (dto.getReasonTypeId() == null) {
            entity = new EncouragementReasonType();
            entity.setEncouragementReasonTypeId(UUID.randomUUID());
        } else {
            entity = reasonTypeRepository.findById(dto.getReasonTypeId())
                    .orElseThrow(() -> new IllegalArgumentException("Record not found for id: " + dto.getReasonTypeId()));
        }

        updateEntityFields(entity, dto);
        return entity;
    }

    public ResponseDTO processEncouragementRequest(EncouragementRequestDTO requestDTO) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setReasonId(requestDTO.getReasonId());

        Set<String> addedTypes = new HashSet<>();
        List<EncouragementReasonTypeDTO> typesToAddOrUpdate = requestDTO.getTypesToAddOrUpdate().stream()
                .map(type -> {
                    String reasonTypeKey = type.getReasonId() + "_" + type.getTypeId();
                    if (addedTypes.contains(reasonTypeKey)) {
                        throw new IllegalArgumentException("Duplicate typeId: " + type.getTypeId() + " for reasonId: " + type.getReasonId());
                    }
                    addedTypes.add(reasonTypeKey);

                    // Check if the EncouragementReasonType already exists
                    Optional<EncouragementReasonType> existingEntityOpt = reasonTypeRepository.findByEncouragementReasonIdAndEncouragementTypeId(type.getReasonId(), type.getTypeId());
                    EncouragementReasonType entity;

                    if (existingEntityOpt.isPresent()) {
                        // If exists, check if fields have changed and update if necessary
                        entity = existingEntityOpt.get();

                        boolean isUpdated = false;

                        if (type.getMaxAmount() != null && !type.getMaxAmount().equals(0)) {
                            entity.setMaxAmount(type.getMaxAmount()); // Change maxAmount if different
                            isUpdated = true;
                        }
                        if (type.getMaxDuration() != null && type.getMaxDuration() != 0) {
                            entity.setMaxDuration(type.getMaxDuration()); // Change maxDuration if different
                            isUpdated = true;
                        }
                        if (type.getDurationType() != null && type.getDurationType() != "") {
                            entity.setDurationType(type.getDurationType()); // Change durationType if different
                            isUpdated = true;
                        }

                        if (isUpdated) {
                            reasonTypeRepository.save(entity);
                        } else {
                            throw new IllegalArgumentException("No changes detected for the existing typeId: " + type.getTypeId() + " for reasonId: " + type.getReasonId());
                        }

                    } else {
                        // If it doesn't exist, create a new entity
                        entity = toEntity(type);
                        reasonTypeRepository.save(entity);
                    }

                    // Set the updated reasonTypeId in the DTO
                    type.setReasonTypeId(entity.getEncouragementReasonTypeId());
                    return type;
                }).collect(Collectors.toList());

        responseDTO.setTypesToAddOrUpdate(typesToAddOrUpdate);

        // Handle deletions
        if (requestDTO.getDeleteTheseTypes() != null && !requestDTO.getDeleteTheseTypes().isEmpty()) {
            requestDTO.getDeleteTheseTypes().forEach(typeId -> {
                if (typeId != null) {
                    Optional<EncouragementReasonType> reasonTypeOpt = reasonTypeRepository.findByEncouragementReasonIdAndEncouragementTypeId(requestDTO.getReasonId(), typeId);
                    if (reasonTypeOpt.isPresent()) {
                        reasonTypeRepository.delete(reasonTypeOpt.get());
                    } else {
                        throw new IllegalArgumentException("Record not found for deletion with typeId: " + typeId + " and reasonId: " + requestDTO.getReasonId());
                    }
                }
            });
        }

        responseDTO.setDeleteTheseTypes(requestDTO.getDeleteTheseTypes());
        return responseDTO;
    }

//////////////

    public List<EncouragementReasonTypeDTO> searchByReasonAndTypeTitles(String reasonTitle, String typeTitle) {
        Specification<EncouragementReasonType> spec = EncouragementReasonTypeSpecification.searchByReasonAndTypeTitles(reasonTitle, typeTitle);
        return reasonTypeRepository.findAll(spec).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EncouragementReasonTypeDTO convertToDTO(EncouragementReasonType entity) {
        return EncouragementReasonTypeDTO.builder()
                .reasonTypeId(entity.getEncouragementReasonTypeId())
                .reasonId(entity.getEncouragementReasonId())
                .typeId(entity.getEncouragementTypeId())
                .maxAmount(entity.getMaxAmount())
                .maxDuration(entity.getMaxDuration())
                .durationType(entity.getDurationType())
                .build();
    }
 //////////////////


}
