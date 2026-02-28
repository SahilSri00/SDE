package com.example.equipment.controller;

import com.example.equipment.dto.MaintenanceRequest;
import com.example.equipment.dto.MaintenanceResponse;
import com.example.equipment.entity.MaintenanceLog;
import com.example.equipment.service.MaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @PostMapping("/maintenance")
    public ResponseEntity<MaintenanceResponse> create(@RequestBody MaintenanceRequest request) {

        MaintenanceLog log = MaintenanceLog.builder()
                .maintenanceDate(request.getMaintenanceDate())
                .notes(request.getNotes())
                .performedBy(request.getPerformedBy())
                .build();

        MaintenanceResponse saved =
                maintenanceService.createMaintenance(request.getEquipmentId(), log);

        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/equipment/{id}/maintenance")
    public ResponseEntity<List<MaintenanceResponse>> getByEquipment(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.getByEquipment(id));
    }
}