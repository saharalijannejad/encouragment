package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "tbl_encouragement_type")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EncouragementType {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  // برای استفاده از NEWID() در SQL Server
    @Column(name = "encouragement_type_id", nullable = false)
    private UUID encouragementTypeId;

    @Column(name = "encouragement_type_title", nullable = false, length = 50)
    private String encouragementTypeTitle;

    @Column(name = "encouragement_type_is_active", nullable = false)
    private boolean encouragementTypeIsActive;

    @Column(name = "encouragement_type_nature_type", nullable = false)
    private byte encouragementTypeNatureType;
}
