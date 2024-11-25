package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuranicEncouragementDTO {

    private String quranicEncouragementId;
    private String quranicSeniorityId;
    private String registrarPersonnelId;
    private String relatedPersonnelId;
    private LocalDateTime createdAt;
    private Byte amount;
    private LocalDateTime updatedAt;
}
