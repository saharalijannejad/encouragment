package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AttachmentDTO {

    private UUID attachmentId; // Nullable for new records
    private String attachmentFile;
    private UUID attachmentQuranicEncouragementId;
    private UUID attachmentGradeEncouragementId;
}
