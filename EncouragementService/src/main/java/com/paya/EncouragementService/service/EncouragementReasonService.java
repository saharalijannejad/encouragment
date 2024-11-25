package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.EncouragementReasonDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.repository.EncouragementReasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class EncouragementReasonService {

    @Autowired
    private EncouragementReasonRepository repository;

    public Page<EncouragementReason> findAllWithFilters(Specification<EncouragementReason> specification, Pageable pageable) {
        return repository.findAll(specification, pageable);
    }

    public EncouragementReason saveOrUpdate(EncouragementReasonDTO dto) {
        EncouragementReason reason = new EncouragementReason();

        if (dto.getEncouragementReasonId() != null) {
            reason.setEncouragementReasonId(dto.getEncouragementReasonId()); // For updates
        }

        reason.setEncouragementReasonTitle(dto.getEncouragementReasonTitle());
        reason.setEncouragementReasonIsActive(dto.isEncouragementReasonIsActive());
        return repository.save(reason); // Auto-generates ID for new records
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
