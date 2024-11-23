package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuranicSeniorityDTO {

    private String quranicSeniorityId;
    private String quranicSeniorityType;
    private String quranicSeniorityAmount;
    private Byte quranicSeniorityMaxAmount;
}
