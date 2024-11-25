package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/encouragement-types")
public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService encouragementTypeService;

    // برای ایجاد یا به‌روزرسانی EncouragementType
    @PostMapping
    public ResponseEntity<EncouragementType> createOrUpdateEncouragementType(@RequestBody EncouragementTypeDTO encouragementTypeDTO) {
        try {
            EncouragementType encouragementType = encouragementTypeService.createOrUpdateEncouragementType(encouragementTypeDTO);
            return new ResponseEntity<>(encouragementType, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // برای دریافت تمام داده‌ها با pagination
    @GetMapping
    public ResponseEntity<Page<EncouragementType>> getAllEncouragementTypes(Pageable pageable) {
        try {
            Page<EncouragementType> encouragementTypes = encouragementTypeService.getAllEncouragementTypes(pageable);
            return new ResponseEntity<>(encouragementTypes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // برای دریافت یک داده خاص با id
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementType> getEncouragementTypeById(@PathVariable("id") String id) {
        try {
            EncouragementType encouragementType = encouragementTypeService.getEncouragementTypeById(id);
            if (encouragementType == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(encouragementType, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // برای حذف یک داده با id
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteEncouragementType(@PathVariable("id") String id) {
        try {
            encouragementTypeService.deleteEncouragementType(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
