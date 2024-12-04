package com.paya.encouragementservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EncouragementTypeDTO {

    private String encouragementTypeId; // Required only for update

    @NotBlank(message = "عنوان نمی‌تواند خالی باشد.")
    private String encouragementTypeTitle;

    @NotNull(message = "وضعیت فعال بودن باید مشخص شود.")
    private Boolean encouragementTypeIsActive;

    @NotNull(message = "نوع طبیعت باید مشخص شود.")
    private Integer encouragementTypeNatureType;
}
