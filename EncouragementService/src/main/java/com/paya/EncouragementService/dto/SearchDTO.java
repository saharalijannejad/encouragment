package com.paya.EncouragementService.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class SearchDTO {
    private UUID reasonId;       // از جمله شناسه دلیل
    private String reasonTitle;  // عنوان دلیل
    private List<EncouragementReasonTypeDTO> types;  // لیستی از انواع (EncouragementReasonTypeDTO)
}