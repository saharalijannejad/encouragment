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

    private List<UUID> personnels;
    private UUID reasonId;
    private String description;
    private EncouragementTypeRequestSpecial type;
}