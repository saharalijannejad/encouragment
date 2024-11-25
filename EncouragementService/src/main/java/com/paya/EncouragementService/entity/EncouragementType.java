package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_encouragement_type")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementType {

    @Id
    @Column(name = "encouragement_type_id", nullable = false, length = 32)
    private String encouragementTypeId;

    @Column(name = "encouragement_type_title", nullable = false, length = 50)
    private String encouragementTypeTitle;

    @Column(name = "encouragement_type_is_active", nullable = false)
    private Boolean encouragementTypeIsActive;

    @Column(name = "encouragement_type_nature_type", nullable = false)
    private Integer encouragementTypeNatureType;
}
