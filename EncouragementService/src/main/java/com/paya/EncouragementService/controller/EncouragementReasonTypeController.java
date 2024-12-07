package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReasonTypeDTO;
import com.paya.EncouragementService.dto.ResultDTO;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/encouragement-reason-types")
public class EncouragementReasonTypeController {

    private final EncouragementReasonTypeService encouragementReasonTypeService;

    public EncouragementReasonTypeController(EncouragementReasonTypeService encouragementReasonTypeService) {
        this.encouragementReasonTypeService = encouragementReasonTypeService;
    }



    // متد GET برای جستجو بر اساس عنوان دلیل
    @GetMapping("/results")
    public ResponseEntity<List<ResultDTO>> getResults() {
        return ResponseEntity.ok(encouragementReasonTypeService.getResults());
    }



}
