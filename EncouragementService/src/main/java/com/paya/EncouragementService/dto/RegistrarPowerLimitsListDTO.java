package com.paya.EncouragementService.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegistrarPowerLimitsListDTO {

    @NotEmpty(message = "The list of registrar power limits cannot be empty")
    @Valid
    private List<RegistrarPowerLimitsDTO> registrarPowerLimits;
}
