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
        // ایجاد شناسه جدید برای رکورد جدید
        if (dto.getAttachmentId() == null) {
            dto.setAttachmentId(UUID.randomUUID()); // ایجاد شناسه به صورت خودکار
        }

        // ساخت Entity جدید از DTO
        Attachment entity = new Attachment();
        entity.setAttachmentId(dto.getAttachmentId()); // شناسه جدید
        entity.setAttachmentFile(dto.getAttachmentFile());
        entity.setAttachmentQuranicEncouragementId(dto.getAttachmentQuranicEncouragementId());
        entity.setAttachmentGradeEncouragementId(dto.getAttachmentGradeEncouragementId());

        // ذخیره رکورد جدید در پایگاه داده
        return repository.save(entity);
    }


    public Attachment updateAttachment(AttachmentDTO dto) {
        // بررسی اینکه آیا شناسه ارسال شده است یا خیر
        if (dto.getAttachmentId() == null) {
            throw new IllegalArgumentException("Attachment ID must not be null for update");
        }

        // تبدیل UUID به String برای جستجو در پایگاه داده (اگر شناسه‌ها به صورت String ذخیره شده‌اند)
        String attachmentIdAsString = dto.getAttachmentId().toString();

        // جستجو برای پیدا کردن entity بر اساس attachmentId
        Attachment entity = repository.findById(attachmentIdAsString)
                .orElseThrow(() -> new IllegalArgumentException("Entity with ID not found"));

        // بروزرسانی فیلدهای موجود در entity با مقادیر جدید از dto
        entity.setAttachmentFile(dto.getAttachmentFile());
        entity.setAttachmentQuranicEncouragementId(dto.getAttachmentQuranicEncouragementId());
        entity.setAttachmentGradeEncouragementId(dto.getAttachmentGradeEncouragementId());

        // ذخیره رکورد بروزرسانی شده در پایگاه داده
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
