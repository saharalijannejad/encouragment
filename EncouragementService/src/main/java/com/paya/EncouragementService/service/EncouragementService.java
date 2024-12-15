package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementCreateRequestSpecial;
import com.paya.EncouragementService.dto.EncouragementSpecialDTO;
import com.paya.EncouragementService.entity.Encouragement;
import com.paya.EncouragementService.repository.EncouragementRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EncouragementService {

    private final EncouragementRepository encouragementRepository;

    // GET Method: Fetch All Encouragements
    public List<EncouragementSpecialDTO> getAllEncouragements() {
        return encouragementRepository.findAll().stream().map(enc -> {
            // Convert entity to DTO
            EncouragementSpecialDTO dto = new EncouragementSpecialDTO();
            dto.setId(enc.getEncouragementId());
            dto.setPerson(null); // Map person info here
            dto.setType(null);   // Map type info here
            dto.setEncouragementCreatedAt(enc.getEncouragementCreatedAt());
            dto.setEncouragementStatus(enc.getEncouragementStatus());
            dto.setDescription(enc.getEncouragementDescription());
            return dto;
        }).collect(Collectors.toList());
    }

    // POST Method: Create New Encouragement
    public Encouragement createEncouragement(EncouragementCreateRequestSpecial request) {
        Encouragement encouragement = new Encouragement();
        encouragement.setEncouragementId(UUID.randomUUID());
        encouragement.setEncouragementRelatedPersonnelIds(request.getPersonnels());
        encouragement.setEncouragementReasonTypeId(request.getReasonId());
        encouragement.setEncouragementDescription(request.getDescription());
        encouragement.setEncouragementAmount(request.getType().getMaxAmount());
        encouragement.setEncouragementAmountType(1); // Default value
        encouragement.setEncouragementStatus(0);    // Default status
        encouragement.setEncouragementCreatedAt(LocalDate.now());
        return encouragementRepository.save(encouragement);
    }

    // PUT Method: Update Existing Encouragement
    public Encouragement updateEncouragement(UUID id, EncouragementCreateRequestSpecial request) {
        Encouragement encouragement = encouragementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Encouragement not found"));

        encouragement.setEncouragementRelatedPersonnelIds(request.getPersonnels());
        encouragement.setEncouragementReasonTypeId(request.getReasonId());
        encouragement.setEncouragementDescription(request.getDescription());
        encouragement.setEncouragementAmount(request.getType().getMaxAmount());
        encouragement.setEncouragementAmountType(1); // Default value
        encouragement.setEncouragementStatus(1);    // Example: Updated status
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
