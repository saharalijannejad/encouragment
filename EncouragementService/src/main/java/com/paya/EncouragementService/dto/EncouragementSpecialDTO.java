package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementSpecialDTO {

    private UUID id;
    private List<PersonSpecialDTO> personnels; // اضافه کردن لیست پرسونل‌ها
    private EncouragementTypeSpecialDTO type;
    private LocalDate encouragementCreatedAt;
    private Integer encouragementStatus;
    private String description;
    private EncouragementReasonSpecialDTO reason;
    private PersonSpecialDTO person; // فیلد person برای نگهداری اطلاعات شخص

    // متد setter برای person به صورت دستی
    public void setPerson(PersonSpecialDTO person) {
        this.person = person;
    }
}
