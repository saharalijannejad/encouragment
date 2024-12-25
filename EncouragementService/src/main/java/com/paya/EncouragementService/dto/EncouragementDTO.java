package com.paya.EncouragementService.dto;

import lombok.*;

import java.math.BigDecimal;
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


    private EncouragementReasonTypeDetailDTO reasonTypeDetails;

    private String encouragementNumber;
    private Long encouragementAmount;
    private Integer encouragementAmountType;
    private String encouragementDescription;
    private Integer encouragementStatus;
    private String encouragementApprovedAt;
    private LocalDate encouragementCreatedAt;


    private String encouragementReasonTitle;
    private String encouragementTypeTitle;
    private BigDecimal maxAmount;
    private Integer maxDuration;
    private String durationType;


    private UUID encouragementReasonId;
    private UUID encouragementTypeId;


}
