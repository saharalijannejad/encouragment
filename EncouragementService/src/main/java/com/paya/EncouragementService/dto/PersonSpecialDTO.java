package com.paya.EncouragementService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonSpecialDTO {
    private UUID personId; // شناسه فرد
    private String fullName; // نام کامل
    private String position; // موقعیت شغلی
}