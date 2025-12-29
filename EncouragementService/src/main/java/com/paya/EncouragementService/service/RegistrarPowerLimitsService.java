package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.RegistrarPowerLimitsSpecification;
import com.paya.EncouragementService.dto.*;
import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.repository.RegistrarPowerLimitsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class RegistrarPowerLimitsService {

    @Autowired
    private RegistrarPowerLimitsRepository repository;

    public PowerLimitsResultDTO getRegistrarPowerLimits(UUID gradeId, UUID positionId, String typeTitle) {

        Specification<RegistrarPowerLimits> spec = Specification.where(RegistrarPowerLimitsSpecification.filterByGradeId(gradeId.toString()))
                .and(RegistrarPowerLimitsSpecification.filterByJobPositionId(positionId.toString()))
                .and(RegistrarPowerLimitsSpecification.filterByEncouragementTypeId(typeTitle));

        List<RegistrarPowerLimits> registrarPowerLimitsList = repository.findAll(spec);

        if (registrarPowerLimitsList.isEmpty()) {
            return new PowerLimitsResultDTO();
        }

        PowerLimitsResultDTO resultDTO = new PowerLimitsResultDTO();
        resultDTO.setGrade(new GradeDTO(gradeId, "Default Grade Title"));
        resultDTO.setPosition(new PositionDTO(positionId, "Default Position Title"));
        resultDTO.setTypes(new ArrayList<>());

        for (RegistrarPowerLimits limit : registrarPowerLimitsList) {
            PowerTypeDTO powerTypeDTO = new PowerTypeDTO();
            powerTypeDTO.setTypeId(limit.getEncouragementTypeId());
            powerTypeDTO.setMaxAmount(BigDecimal.valueOf(limit.getMaxAmount()));
            powerTypeDTO.setMaxDuration(limit.getMaxDuration());
            powerTypeDTO.setDurationType(String.valueOf(limit.getDurationType()));
            resultDTO.getTypes().add(powerTypeDTO);
        }

        return resultDTO;
    }

    public PowerLimitsResultDTO updateRegistrarPowerLimits(PowerLimitsRequestDTO requestDTO) {
        UUID gradeId = requestDTO.getGradeId();
        UUID positionId = requestDTO.getPositionId();

        List<RegistrarPowerLimits> registrarPowerLimitsList = repository.findByGradeIdAndJobPositionId(gradeId, positionId);

        if (registrarPowerLimitsList.isEmpty()) {
            registrarPowerLimitsList = new ArrayList<>();
        }

        for (UUID typeId : requestDTO.getDeleteTheseTypes()) {
            repository.deleteByEncouragementTypeId(typeId);
        }

        for (PowerTypeDTO typeDTO : requestDTO.getTypesToAddOrUpdate()) {
            RegistrarPowerLimits existingRecord = registrarPowerLimitsList.stream()
                    .filter(r -> r.getEncouragementTypeId().equals(typeDTO.getTypeId()))
                    .findFirst()
                    .orElse(null);

            if (existingRecord != null) {
                existingRecord.setMaxAmount(typeDTO.getMaxAmount().longValue());
                existingRecord.setMaxDuration(typeDTO.getMaxDuration());
                existingRecord.setDurationType(Integer.valueOf(typeDTO.getDurationType()));
                repository.save(existingRecord);
            } else {
                RegistrarPowerLimits newRecord = new RegistrarPowerLimits();
                newRecord.setGradeId(gradeId);
                newRecord.setJobPositionId(positionId);
                newRecord.setEncouragementTypeId(typeDTO.getTypeId());
                newRecord.setMaxAmount(typeDTO.getMaxAmount().longValue());
                newRecord.setMaxDuration(typeDTO.getMaxDuration());
                newRecord.setDurationType(Integer.valueOf(typeDTO.getDurationType()));
                repository.save(newRecord);
            }
        }

        return getRegistrarPowerLimits(gradeId, positionId, requestDTO.getTypesToAddOrUpdate().get(0).getTypeTitle());
    }
}
