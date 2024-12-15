package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementCreateRequestSpecial {

    private List<UUID> personnels;  // لیستی از UUID پرسنل‌ها
    private UUID reasonId;  // دلیل تشویق
    private String description;  // توضیحات
    private EncouragementTypeRequestSpecial type;  // نوع تشویق
}