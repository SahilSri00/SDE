package com.example.equipment.controller;

import com.example.equipment.dto.EquipmentRequest;
import com.example.equipment.dto.EquipmentResponse;
import com.example.equipment.entity.Equipment;
import com.example.equipment.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;

    @GetMapping
    public ResponseEntity<List<EquipmentResponse>> getAll() {
        return ResponseEntity.ok(equipmentService.getAll());
    }

    @PostMapping
    public ResponseEntity<EquipmentResponse> create(@RequestBody EquipmentRequest request) {

        Equipment equipment = Equipment.builder()
                .name(request.getName())
                .status(request.getStatus())
                .lastCleanedDate(request.getLastCleanedDate())
                .build();

        EquipmentResponse saved = equipmentService.create(equipment, request.getTypeId());
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentResponse> update(
            @PathVariable Long id,
            @RequestBody EquipmentRequest request
    ) {

        Equipment equipment = Equipment.builder()
                .name(request.getName())
                .status(request.getStatus())
                .lastCleanedDate(request.getLastCleanedDate())
                .build();

        EquipmentResponse updated =
                equipmentService.update(id, equipment, request.getTypeId());

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}