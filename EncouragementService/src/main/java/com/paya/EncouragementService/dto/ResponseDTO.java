package com.paya.EncouragementService.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ResponseDTO {
    private UUID reasonId; // دلیل
    private List<EncouragementReasonTypeDTO> typesToAddOrUpdate; // لیستی از انواع برای اضافه یا به روز رسانی
    private List<UUID> deleteTheseTypes; // لیستی از انواع برای حذف
    // اضافه کردن فیلد reasonTypeId به پاسخ
    private UUID reasonTypeId;  // برای ذخیره شناسه مربوط به نوع تشویق

    // یا می‌توانید در لیست typesToAddOrUpdate این فیلد را برای هر رکورد برگشت دهید
}