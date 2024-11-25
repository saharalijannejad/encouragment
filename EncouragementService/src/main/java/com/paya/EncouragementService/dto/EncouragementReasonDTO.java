package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EncouragementReasonDTO {

    private String encouragementReasonId; // Optional for creation, mandatory for updates
    private String encouragementReasonTitle;
    private boolean encouragementReasonIsActive;
}
