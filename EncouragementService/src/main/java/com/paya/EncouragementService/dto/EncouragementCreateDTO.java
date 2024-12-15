package com.paya.EncouragementService.dto;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementCreateDTO {
    private List<UUID> relatedPersonnelIds;
    private UUID reasonTypeId;
    private UUID reasonId;
    private Double amount;
    private String description;
    private Integer status;
}