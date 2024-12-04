package com.paya.encouragementservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(
        name = "tbl_encouragement_type",
        uniqueConstraints = {@UniqueConstraint(columnNames = "encouragement_type_title")}
)
public class EncouragementType {

    @Id
    @Column(name = "encouragement_type_id", length = 36)
    private String encouragementTypeId;

    @Column(name = "encouragement_type_title", nullable = false, length = 50)
    private String encouragementTypeTitle;

    @Column(name = "encouragement_type_is_active", nullable = false)
    private Boolean encouragementTypeIsActive;

    @Column(name = "encouragement_type_nature_type", nullable = false)
    private Integer encouragementTypeNatureType;
}
