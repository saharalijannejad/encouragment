package com.paya.EncouragementService.controller;


import com.paya.EncouragementService.dto.AttachmentDTO;
import com.paya.EncouragementService.entity.Attachment;
import com.paya.EncouragementService.service.AttachmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {

    @Autowired
    private AttachmentService service;

    @PostMapping("/create")
    public ResponseEntity<Attachment> createAttachment(@RequestBody @Valid AttachmentDTO dto) {
        // ایجاد رکورد جدید و بازگشت آن
        Attachment entity = service.createAttachment(dto);
        return ResponseEntity.status(201).body(entity);
    }

    // متد بروزرسانی رکورد موجود
    @PatchMapping("/update")
    public ResponseEntity<Attachment> updateAttachment(@RequestBody @Valid AttachmentDTO dto) {
        // بررسی اینکه شناسه ارسال شده باشد
        if (dto.getAttachmentId() == null) {
            return ResponseEntity.badRequest().build(); // اگر شناسه ارسال نشده باشد
        }

        // بروزرسانی رکورد و بازگشت آن
        Attachment entity = service.updateAttachment(dto);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attachment> getAttachmentById(@PathVariable String id) {
        return service.getAttachmentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttachment(@PathVariable String id) {
        service.deleteAttachment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<Attachment>> getAttachments(
            @RequestParam(required = false) String quranicId,
            @RequestParam(required = false) String gradeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Attachment> result = service.getAttachments(quranicId, gradeId, page, size);
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
