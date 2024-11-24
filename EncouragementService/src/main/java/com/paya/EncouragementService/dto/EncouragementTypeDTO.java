package com.paya.EncouragementService.dto;

import lombok.Data;

@Data
public class EncouragementTypeDTO {
    private String id;
    private String title;
    private Boolean isActive;
    private Byte natureType;
}
