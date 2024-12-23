package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EncouragementCreateRequestSpecial {
    private List<UUID> encouragementRelatedPersonnelIds;  // لیست افراد
    private UUID reasonId;  // شناسه دلیل
    private String description;  // توضیحات
    private EncouragementTypeRequestSpecial type;  // نوع تشویق
    private UUID encouragementRegistrarPersonnelId;  // شناسه ثبت‌کننده
    private BigDecimal amount;  // مبلغ تشویق
    private Integer amountType;  // نوع مبلغ
    private Integer status;  // وضعیت تشویق
    private Date approvedAt;  // تاریخ تایید
}