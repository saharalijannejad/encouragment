package com.paya.EncouragementService.dto;



import lombok.Data;
import java.util.List;
import java.util.UUID;

@Data
public class RegistrarPowerLimitsRequestDTO {

    private UUID gradeId;
    private UUID positionId;
    private List<PowerTypeDTO> typesToAddOrUpdate;
    private List<UUID> deleteTheseTypes;
}
