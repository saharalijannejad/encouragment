package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementDTO {
    private UUID encouragementId;
    private List<UUID> encouragementRelatedPersonnelIds;
    private UUID encouragementRegistrarPersonnelId;
    private UUID encouragementApproverPersonnelId;
    private UUID encouragementReasonTypeId;
    private String encouragementNumber;
    private Long encouragementAmount;
    private Integer encouragementAmountType;
    private String encouragementDescription;
    private Integer encouragementStatus;
    private String encouragementApprovedAt;
    private LocalDate encouragementCreatedAt;
    private List<PersonSpecialDTO> person; // لیست از اشخاص
}