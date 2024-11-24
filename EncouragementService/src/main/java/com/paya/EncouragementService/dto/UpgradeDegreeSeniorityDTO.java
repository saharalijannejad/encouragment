package com.paya.EncouragementService.dto;

import lombok.Data;

/**
 * DTO برای انتقال داده‌های مربوط به ارشدیت
 */
@Data
public class UpgradeDegreeSeniorityDTO {
    private String id; // شناسه
    private Integer fromDegree; // از مقطع تحصیلی
    private Integer toDegree; // به مقطع تحصیلی
    private Boolean isActive; // وضعیت
    private Integer maxAmount; // حداکثر میزان ارشدیت
}