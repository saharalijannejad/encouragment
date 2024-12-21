package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.AttachmentDTO;
import com.paya.EncouragementService.entity.Attachment;
import com.paya.EncouragementService.repository.AttachmentRepository;
import com.paya.EncouragementService.specification.AttachmentSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AttachmentService {

    @Autowired
    private AttachmentRepository repository;

    public Attachment createAttachment(AttachmentDTO dto) {

        if (dto.getAttachmentId() == null) {
            dto.setAttachmentId(UUID.randomUUID());
        }


        Attachment entity = new Attachment();
        entity.setAttachmentId(dto.getAttachmentId());
        entity.setAttachmentFile(dto.getAttachmentFile());
        entity.setAttachmentQuranicEncouragementId(dto.getAttachmentQuranicEncouragementId());
        entity.setAttachmentGradeEncouragementId(dto.getAttachmentGradeEncouragementId());


        return repository.save(entity);
    }


    public Attachment updateAttachment(AttachmentDTO dto) {

        if (dto.getAttachmentId() == null) {
            throw new IllegalArgumentException("Attachment ID must not be null for update");
        }


        String attachmentIdAsString = dto.getAttachmentId().toString();


        Attachment entity = repository.findById(attachmentIdAsString)
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));


        entity.setAttachmentFile(dto.getAttachmentFile());
        entity.setAttachmentQuranicEncouragementId(dto.getAttachmentQuranicEncouragementId());
        entity.setAttachmentGradeEncouragementId(dto.getAttachmentGradeEncouragementId());


        return repository.save(entity);
    }



    public Page<Attachment> getAttachments(String quranicId, String gradeId, int page, int size) {
        Specification<Attachment> spec = Specification
                .where(AttachmentSpecification.filterByQuranicEncouragementId(quranicId))
                .and(AttachmentSpecification.filterByGradeEncouragementId(gradeId));

        return repository.findAll(spec, PageRequest.of(page, size));
    }

    public Optional<Attachment> getAttachmentById(String id) {
        return repository.findById(id);
    }

    public void deleteAttachment(String id) {
        repository.deleteById(id);
    }
}
