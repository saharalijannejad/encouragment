package com.paya.EncouragementService.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementReasonTypeListDTO {

    @NotEmpty(message = "The list of encouragement reason types cannot be empty")
    @Valid
    private List<EncouragementReasonTypeDTO> encouragementReasonTypes;
}