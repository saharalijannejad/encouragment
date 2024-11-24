package com.paya.EncouragementService.dto;


import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuranicSeniorityDTO {

    @NotNull
    @Size(min = 32, max = 32)
    private String quranicSeniorityId;

    @Size(max = 50)
    private String quranicSeniorityType;

    @Size(max = 50)
    private String quranicSeniorityAmount;

    private Byte quranicSeniorityMaxAmount;
}
