package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;  // اضافه کردن LocalDate
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EncouragementDTO {

    private String encouragementId; // nullable for new records

    @NotNull(message = "Related personnel IDs are required")
    private List<String> encouragementRelatedPersonnelIds; // لیست شناسه‌های تشویق شونده

    @NotNull(message = "Registrar personnel ID is required")
    private String encouragementRegistrarPersonnelId;

    @NotNull(message = "Approver personnel ID is required")
    private String encouragementApproverPersonnelId;

    @NotNull(message = "Reason type ID is required")
    private String encouragementReasonTypeId;

    @NotNull(message = "Number is required")
    private String encouragementNumber;

    @NotNull(message = "Amount is required")
    private Long encouragementAmount;

    @NotNull(message = "Amount type is required")
    private Integer encouragementAmountType;

    @NotNull(message = "Description is required")
    private String encouragementDescription;

    @NotNull(message = "Status is required")
    private Integer encouragementStatus;

    private String encouragementApprovedAt;

    @NotNull(message = "Creation date is required")
    private LocalDate encouragementCreatedAt;  // تغییر به LocalDate
}
