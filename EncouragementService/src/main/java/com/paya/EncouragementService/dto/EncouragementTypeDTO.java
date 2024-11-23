package com.paya.EncouragementService.dto;

import lombok.Data;

@Data
public class EncouragementTypeDTO {

    private String encouragementTypeId;
    private String encouragementTypeTitle;
    private boolean encouragementTypeStatus;
    private byte encouragementTypeNatureType;
}