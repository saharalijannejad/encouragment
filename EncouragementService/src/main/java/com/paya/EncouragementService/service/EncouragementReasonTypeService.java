package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementReasonTypeDTO;
import com.paya.EncouragementService.dto.EncouragementReasonTypeGroupedDTO;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.repository.EncouragementReasonTypeRepository;
import com.paya.EncouragementService.Specification.EncouragementReasonTypeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EncouragementReasonTypeService {

    @Autowired
    private EncouragementReasonTypeRepository repository;

    public List<EncouragementReasonType> createEncouragementReasonTypes(List<EncouragementReasonTypeDTO> dtos) {
        return dtos.stream().map(dto -> {
            EncouragementReasonType entity = new EncouragementReasonType();
            entity.setId(UUID.randomUUID().toString().replace("-", ""));
            entity.setEncouragementReasonId(dto.getEncouragementReasonId());
            entity.setEncouragementTypeId(dto.getEncouragementTypeId());
            entity.setMaxAmount(dto.getMaxAmount());
            entity.setMaxDuration(dto.getMaxDuration());
            entity.setDurationType(dto.getDurationType());
            return repository.save(entity);
        }).toList();
    }

    public List<EncouragementReasonType> updateEncouragementReasonTypes(List<EncouragementReasonTypeDTO> dtos) {
        return dtos.stream().map(dto -> {
            EncouragementReasonType entity = repository.findById(dto.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Entity with ID " + dto.getId() + " not found"));
            entity.setEncouragementReasonId(dto.getEncouragementReasonId());
            entity.setEncouragementTypeId(dto.getEncouragementTypeId());
            entity.setMaxAmount(dto.getMaxAmount());
            entity.setMaxDuration(dto.getMaxDuration());
            entity.setDurationType(dto.getDurationType());
            return repository.save(entity);
        }).toList();
    }

    public Page<EncouragementReasonType> getEncouragementReasonTypes(String reasonId, String typeId, Integer durationType, int page, int size) {
        Specification<EncouragementReasonType> spec = Specification
                .where(EncouragementReasonTypeSpecification.filterByEncouragementReasonId(reasonId))
                .and(EncouragementReasonTypeSpecification.filterByEncouragementTypeId(typeId))
                .and(EncouragementReasonTypeSpecification.filterByDurationType(durationType));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public void deleteEncouragementReasonType(String id) {
        repository.deleteById(id);
    }

    public Optional<EncouragementReasonType> getEncouragementReasonTypeById(String id) {
        return repository.findById(id);
    }

    public List<EncouragementReasonTypeGroupedDTO> getGroupedEncouragementReasonTypes(String reasonId, String typeId, Integer durationType) {
        Specification<EncouragementReasonType> spec = Specification
                .where(EncouragementReasonTypeSpecification.filterByEncouragementReasonId(reasonId))
                .and(EncouragementReasonTypeSpecification.filterByEncouragementTypeId(typeId))
                .and(EncouragementReasonTypeSpecification.filterByDurationType(durationType));

        List<EncouragementReasonType> entities = repository.findAll(spec);

        return entities.stream()
                .collect(Collectors.groupingBy(EncouragementReasonType::getEncouragementReasonId))
                .entrySet().stream()
                .map(entry -> new EncouragementReasonTypeGroupedDTO(
                        entry.getKey(),
                        entry.getValue().stream().map(entity -> new EncouragementReasonTypeDTO(
                                entity.getId(),
                                entity.getEncouragementReasonId(),
                                entity.getEncouragementTypeId(),
                                entity.getMaxAmount(),
                                entity.getMaxDuration(),
                                entity.getDurationType()
                        )).toList()
                )).toList();
    }


}
