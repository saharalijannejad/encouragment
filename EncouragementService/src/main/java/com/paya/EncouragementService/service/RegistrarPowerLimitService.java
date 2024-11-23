package com.paya.EncouragementService.service;

import com.paya.EncouragementService.entity.RegistrarPowerLimit;
import com.paya.EncouragementService.repository.RegistrarPowerLimitRepository;
import org.springframework.beans.factory.annotation.Autowired;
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
}
