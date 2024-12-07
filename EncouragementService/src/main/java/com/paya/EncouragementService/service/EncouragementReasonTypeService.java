package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.ReasonDTO;
import com.paya.EncouragementService.dto.ResultDTO;
import com.paya.EncouragementService.dto.TypeDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import com.paya.EncouragementService.repository.EncouragementTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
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
        return reasons.stream().map(reason -> {
            ResultDTO resultDTO = new ResultDTO();

            // تنظیم Reason
            ReasonDTO reasonDTO = new ReasonDTO();
            reasonDTO.setReasonId(reason.getEncouragementReasonId());
            reasonDTO.setReasonTitle(reason.getEncouragementReasonTitle());
            resultDTO.setReason(reasonDTO);

            // تنظیم Type‌های مرتبط
            List<TypeDTO> typeList = reasonTypes.stream()
                    .filter(rt -> rt.getEncouragementReasonId().equals(reason.getEncouragementReasonId()))
                    .map(rt -> {
                        EncouragementType type = typeMap.get(rt.getEncouragementTypeId());
                        TypeDTO typeDTO = new TypeDTO();
                        typeDTO.setTypeId(type.getEncouragementTypeId());
                        typeDTO.setTypeTitle(type.getEncouragementTypeTitle());
                        typeDTO.setMaxAmount(rt.getMaxAmount());
                        typeDTO.setMaxDuration(rt.getMaxDuration());
                        typeDTO.setDurationType(rt.getDurationType());
                        return typeDTO;
                    })
                    .collect(Collectors.toList());

            resultDTO.setTypes(typeList);

            return resultDTO;
        }).collect(Collectors.toList());
    }


}
