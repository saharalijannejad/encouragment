package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementTypeDTO {

    private String encouragementTypeId;  // همانطور که در Entity از UUID استفاده می‌شود، در DTO می‌توانید از String استفاده کنید
    private String encouragementTypeTitle;
    private boolean encouragementTypeIsActive;
    private byte encouragementTypeNatureType;
}
