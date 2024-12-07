package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "tbl_encouragement_type", uniqueConstraints = {
        @UniqueConstraint(columnNames = "encouragement_type_title")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EncouragementType {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "encouragement_type_id", columnDefinition = "CHAR(36)")
    private UUID encouragementTypeId;

    @Column(name = "encouragement_type_title", length = 50, nullable = false, unique = true)
    private String encouragementTypeTitle;

    @Column(name = "encouragement_type_is_active", nullable = false)
    private boolean encouragementTypeIsActive = true;

    @Column(name = "encouragement_type_nature_type", nullable = false)
    private int encouragementTypeNatureType;
}
