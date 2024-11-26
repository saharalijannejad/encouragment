package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.RegistrarPowerLimitsSpecification;
import com.paya.EncouragementService.dto.RegistrarPowerLimitsDTO;
import com.paya.EncouragementService.entity.RegistrarPowerLimits;
import com.paya.EncouragementService.repository.RegistrarPowerLimitsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class RegistrarPowerLimitsService {

    @Autowired
    private RegistrarPowerLimitsRepository repository;

    public RegistrarPowerLimits createRegistrarPowerLimits(RegistrarPowerLimitsDTO dto) {
        RegistrarPowerLimits entity = new RegistrarPowerLimits();
        entity.setId(UUID.randomUUID().toString().replace("-", ""));
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setGradeId(dto.getGradeId());
        entity.setJobPositionId(dto.getJobPositionId());
        entity.setMaxAmount(dto.getMaxAmount());
        entity.setMaxDuration(dto.getMaxDuration());
        entity.setDurationType(dto.getDurationType());
        return repository.save(entity);
    }

    public RegistrarPowerLimits updateRegistrarPowerLimits(RegistrarPowerLimitsDTO dto) {
        RegistrarPowerLimits entity = repository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Entity not found"));
        entity.setEncouragementTypeId(dto.getEncouragementTypeId());
        entity.setGradeId(dto.getGradeId());
        entity.setJobPositionId(dto.getJobPositionId());
        entity.setMaxAmount(dto.getMaxAmount());
        entity.setMaxDuration(dto.getMaxDuration());
        entity.setDurationType(dto.getDurationType());
        return repository.save(entity);
    }

    public Page<RegistrarPowerLimits> getRegistrarPowerLimits(String encouragementTypeId, String gradeId, String jobPositionId, int page, int size) {
        Specification<RegistrarPowerLimits> spec = Specification
                .where(RegistrarPowerLimitsSpecification.filterByEncouragementTypeId(encouragementTypeId))
                .and(RegistrarPowerLimitsSpecification.filterByGradeId(gradeId))
                .and(RegistrarPowerLimitsSpecification.filterByJobPositionId(jobPositionId));
        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteRegistrarPowerLimits(String id) {
        repository.deleteById(id);
    }

    public Optional<RegistrarPowerLimits> getRegistrarPowerLimitsById(String id) {
        return repository.findById(id);
    }
}
