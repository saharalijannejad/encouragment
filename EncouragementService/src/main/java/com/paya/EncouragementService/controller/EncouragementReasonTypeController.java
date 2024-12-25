package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementReasonTypeDTO;
import com.paya.EncouragementService.dto.EncouragementRequestDTO;
import com.paya.EncouragementService.dto.ResponseDTO;
import com.paya.EncouragementService.dto.ResultDTO;
import com.paya.EncouragementService.entity.EncouragementReasonType;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/encouragement-reason-types")
public class EncouragementReasonTypeController {

    private final EncouragementReasonTypeService encouragementReasonTypeService;

    public EncouragementReasonTypeController(EncouragementReasonTypeService encouragementReasonTypeService) {
        this.encouragementReasonTypeService = encouragementReasonTypeService;
    }

    @GetMapping("/results")
    public ResponseEntity<List<ResultDTO>> getResults(
            @RequestParam(required = false) String reasonTitle,
            @RequestParam(required = false) String typeTitle,
            @RequestParam(required = false) BigDecimal maxAmount,
            @RequestParam(required = false) Integer maxDuration,
            @RequestParam(required = false) String durationType
    ) {
        List<ResultDTO> results = encouragementReasonTypeService.getResults(reasonTitle, typeTitle, maxAmount, maxDuration, durationType);
        return ResponseEntity.ok(results);
    }


    @PostMapping("/process")
    public ResponseEntity<?> processEncouragementRequest(@Valid @RequestBody EncouragementRequestDTO requestDTO) {
        try {
            // پردازش درخواست
            ResponseDTO responseDTO = encouragementReasonTypeService.processEncouragementRequest(requestDTO);
            return ResponseEntity.ok(responseDTO);
        } catch (IllegalArgumentException ex) {
            // مدیریت خطای معتبر نبودن ورودی‌ها
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", ex.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception ex) {
            // مدیریت سایر خطاها
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An unexpected error occurred: " + ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }



    public ResponseEntity<List<EncouragementReasonTypeDTO>> searchByReasonAndTypeTitles(
            @RequestParam(required = false) String reasonTitle,
            @RequestParam(required = false) String typeTitle) {

        // If both reasonTitle and typeTitle are empty, return empty list
        if ((reasonTitle == null || reasonTitle.isEmpty()) && (typeTitle == null || typeTitle.isEmpty())) {
            return ResponseEntity.ok(Collections.emptyList());
        }

        List<EncouragementReasonTypeDTO> results = encouragementReasonTypeService.searchByReasonAndTypeTitles(reasonTitle, typeTitle);
        return ResponseEntity.ok(results);
    }

}
