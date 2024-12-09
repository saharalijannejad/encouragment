package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementRequestDTO;
import com.paya.EncouragementService.dto.ResponseDTO;
import com.paya.EncouragementService.dto.ResultDTO;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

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


    ////////////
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

    ///////////////



}
