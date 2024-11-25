package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.Specification.EncouragementReasonSpecification;
import com.paya.EncouragementService.dto.EncouragementReasonDTO;
import com.paya.EncouragementService.entity.EncouragementReason;
import com.paya.EncouragementService.service.EncouragementReasonService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-reasons")
public class EncouragementReasonController {

    @Autowired
    private EncouragementReasonService service;

    @GetMapping
    public Page<EncouragementReason> getAll(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            @ParameterObject Pageable pageable) {

        Specification<EncouragementReason> specification =
                Specification.where(EncouragementReasonSpecification.hasTitle(title))
                        .and(EncouragementReasonSpecification.isActive(isActive));

        return service.findAllWithFilters(specification, pageable);
    }

    @PostMapping
    public EncouragementReason createOrUpdate(@RequestBody EncouragementReasonDTO dto) {
        return service.saveOrUpdate(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
