package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementRequestDTO;
import com.paya.EncouragementService.dto.ResponseDTO;
import com.paya.EncouragementService.dto.ResultDTO;
import com.paya.EncouragementService.service.EncouragementReasonTypeService;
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
    public ResponseEntity<ResponseDTO> processEncouragementRequest(@RequestBody EncouragementRequestDTO requestDTO) {
        // پردازش درخواست و برگشت نتیجه
        ResponseDTO responseDTO = encouragementReasonTypeService.processEncouragementRequest(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }
    ///////////////



}
