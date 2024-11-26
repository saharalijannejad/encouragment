package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_attachment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {

    @Id
    @Column(name = "attachment_id", nullable = false, length = 32)
    private String attachmentId;

    @Column(name = "attachment_file", nullable = false, columnDefinition = "nvarchar(max)")
    private String attachmentFile;

    @Column(name = "attachment_quranic_encouragement_id", nullable = true, length = 32)
    private String attachmentQuranicEncouragementId;

    @Column(name = "attachment_grade_encouragement_id", nullable = true, length = 32)
    private String attachmentGradeEncouragementId;
}
