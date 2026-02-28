package com.example.equipment.service;

import com.example.equipment.dto.MaintenanceResponse;
import com.example.equipment.entity.Equipment;
import com.example.equipment.entity.MaintenanceLog;
import com.example.equipment.repository.EquipmentRepository;
import com.example.equipment.repository.MaintenanceLogRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final MaintenanceLogRepository maintenanceLogRepository;
    private final EquipmentRepository equipmentRepository;

    private MaintenanceResponse toResponse(MaintenanceLog log) {
        return MaintenanceResponse.builder()
                .id(log.getId())
                .maintenanceDate(log.getMaintenanceDate())
                .notes(log.getNotes())
                .performedBy(log.getPerformedBy())
                .build();
    }

    @Transactional
    public MaintenanceResponse createMaintenance(Long equipmentId, MaintenanceLog log) {

        Equipment equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EntityNotFoundException("Equipment not found"));

        log.setEquipment(equipment);

        // Business rule
        equipment.setStatus("Active");
        equipment.setLastCleanedDate(log.getMaintenanceDate());

        equipmentRepository.save(equipment);

        MaintenanceLog saved = maintenanceLogRepository.save(log);
        return toResponse(saved);
    }

    public List<MaintenanceResponse> getByEquipment(Long equipmentId) {

        if (!equipmentRepository.existsById(equipmentId)) {
            throw new EntityNotFoundException("Equipment not found");
        }

        return maintenanceLogRepository.findByEquipmentId(equipmentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}