package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tbl_attachment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID attachmentId;


    @Column(name = "attachment_file", nullable = false, columnDefinition = "nvarchar(max)")
    private String attachmentFile;

    @Column(name = "attachment_quranic_encouragement_id", nullable = true, columnDefinition = "uniqueidentifier")
    private UUID attachmentQuranicEncouragementId;

    @Column(name = "attachment_grade_encouragement_id", nullable = true, columnDefinition = "uniqueidentifier")
    private UUID attachmentGradeEncouragementId;
}
