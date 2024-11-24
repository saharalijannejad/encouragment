package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "tbl_encouragement_type")
public class EncouragementType {

    @Id
    @Column(name = "encouragement_type_id", length = 32, nullable = false)
    private String id;

    @Column(name = "encouragement_type_title", length = 50, nullable = false)
    private String title;

    @Column(name = "encouragement_type_is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "encouragement_type_nature_type", nullable = false)
    private Byte natureType;
}
