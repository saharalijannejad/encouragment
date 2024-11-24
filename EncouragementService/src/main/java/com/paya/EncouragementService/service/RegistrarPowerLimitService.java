package com.paya.EncouragementService.service;

import com.paya.EncouragementService.Specification.RegistrarPowerLimitSpecification;
import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import com.paya.EncouragementService.repository.RegistrarPowerLimitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RegistrarPowerLimitService {

    private final RegistrarPowerLimitRepository registrarPowerLimitRepository;

    @Autowired
    public RegistrarPowerLimitService(RegistrarPowerLimitRepository registrarPowerLimitRepository) {
        this.registrarPowerLimitRepository = registrarPowerLimitRepository;
    }

    public Optional<RegistrarPowerLimit> getPowerLimitById(String id) {
        return registrarPowerLimitRepository.findById(id);
    }

    public RegistrarPowerLimit createOrUpdatePowerLimit(RegistrarPowerLimit registrarPowerLimit) {
        return registrarPowerLimitRepository.save(registrarPowerLimit);
    }

    public void deletePowerLimit(String id) {
        registrarPowerLimitRepository.deleteById(id);
    }

    public Page<RegistrarPowerLimit> getPowerLimitsWithFilters(
            String registrarPowerLimitsId,
            String registrarPowerLimitsEncouragementTypeId,
            String registrarPowerLimitsGradeId,
            String registrarPowerLimitsJobPositionId,
            Long registrarPowerLimitsMaxAmount,
            Byte registrarPowerLimitsMaxDuration,
            Byte registrarPowerLimitsDurationType,
            Pageable pageable) {

        return registrarPowerLimitRepository.findAll(
                RegistrarPowerLimitSpecification.getFilterSpecification(
                        registrarPowerLimitsId,
                        registrarPowerLimitsEncouragementTypeId,
                        registrarPowerLimitsGradeId,
                        registrarPowerLimitsJobPositionId,
                        registrarPowerLimitsMaxAmount,
                        registrarPowerLimitsMaxDuration,
                        registrarPowerLimitsDurationType
                ), pageable);
    }
}
