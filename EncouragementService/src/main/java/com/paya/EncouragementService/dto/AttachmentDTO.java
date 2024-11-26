package com.paya.EncouragementService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AttachmentDTO {

    private String attachmentId; // Nullable for new records

    @NotNull(message = "File is required")
    private String attachmentFile;

    private String attachmentQuranicEncouragementId;

    private String attachmentGradeEncouragementId;
}
