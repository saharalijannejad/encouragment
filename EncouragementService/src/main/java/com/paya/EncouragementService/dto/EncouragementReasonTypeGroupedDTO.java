package com.paya.EncouragementService.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReasonTypeGroupedDTO {
    private String reasonId;
    private List<EncouragementReasonTypeDTO> types;
}
