package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.dto.EncouragementTypeDTO;
import com.paya.EncouragementService.entity.EncouragementType;
import com.paya.EncouragementService.service.EncouragementTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // این حتماً باید باشد
@RequestMapping("/api/encouragement-type")

public class EncouragementTypeController {

    @Autowired
    private EncouragementTypeService service;

    /**
     * Fetch all Encouragement Types with optional filtering
     *
     * @param title       Optional filter by title (like search)
     * @param isActive    Optional filter by active status (true/false)
     * @param natureType  Optional filter by nature type (0, 1, 2)
     * @return List of filtered encouragement types
     */

    @GetMapping
    public ResponseEntity<List<EncouragementType>> getEncouragementTypes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Integer natureType) {
        List<EncouragementType> result = service.getEncouragementTypes(title, isActive, natureType);
        return ResponseEntity.ok(result);
    }





    /**
     * Create a new Encouragement Type or update an existing one.
     * If the ID is provided in the DTO, it will update the entity; otherwise, it creates a new one.
     *
     * @param dto Data Transfer Object with encouragement type details
     * @return The created or updated EncouragementType entity
     */

    @PostMapping
    public ResponseEntity<EncouragementType> createOrUpdate(@RequestBody @Valid EncouragementTypeDTO dto) {
        EncouragementType entity = service.createOrUpdateEncouragementType(dto);
        return ResponseEntity.ok(entity);
    }

    /**
     * Fetch an Encouragement Type by its ID.
     *
     * @param id UUID of the Encouragement Type
     * @return The found Encouragement Type or a 404 status if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<EncouragementType> getEncouragementTypeById(@PathVariable String id) {
        Optional<EncouragementType> entity = service.getEncouragementTypeById(id);
        return entity.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Delete an Encouragement Type by its ID.
     *
     * @param id UUID of the Encouragement Type
     * @return A 204 No Content response if the deletion was successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEncouragementType(@PathVariable String id) {
        service.deleteEncouragementType(id);
        return ResponseEntity.noContent().build();
    }
}
