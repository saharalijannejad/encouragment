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

    // `EncouragementReasonTypeDetailDTO` برای اطلاعات بیشتر در مورد نوع دلیل
    private EncouragementReasonTypeDetailDTO reasonTypeDetails;

    private String encouragementNumber;
    private Long encouragementAmount;
    private Integer encouragementAmountType;
    private String encouragementDescription;
    private Integer encouragementStatus;
    private String encouragementApprovedAt;
    private LocalDate encouragementCreatedAt;

    // فیلدهای جدید برای جزئیات `EncouragementReasonType`
    private String encouragementReasonTitle;
    private String encouragementTypeTitle;
    private BigDecimal maxAmount;
    private Integer maxDuration;
    private String durationType;

    // فیلدهای جدید برای `reasonId` و `typeId`
    private UUID encouragementReasonId;  // برای ذخیره `reasonId`
    private UUID encouragementTypeId;    // برای ذخیره `typeId`

    // اگر نیاز دارید که اعتبارسنجی هم انجام دهید، از @NotNull استفاده کنید
    // @NotNull(message = "Reason ID cannot be null")
    // private UUID encouragementReasonId;
}
