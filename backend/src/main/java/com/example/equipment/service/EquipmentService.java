package com.example.equipment.service;

import com.example.equipment.dto.EquipmentResponse;
import com.example.equipment.entity.Equipment;
import com.example.equipment.entity.EquipmentType;
import com.example.equipment.exception.BusinessException;
import com.example.equipment.repository.EquipmentRepository;
import com.example.equipment.repository.EquipmentTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentTypeRepository equipmentTypeRepository;

    // ✅ Convert Entity → Response DTO
    private EquipmentResponse toResponse(Equipment equipment) {
        return EquipmentResponse.builder()
                .id(equipment.getId())
                .name(equipment.getName())
                .status(equipment.getStatus())
                .lastCleanedDate(equipment.getLastCleanedDate())
                .typeId(equipment.getType().getId())
                .typeName(equipment.getType().getName())
                .build();
    }

    // 🔥 Centralized Business Validation
    private void validateActiveStatus(String status, LocalDate lastCleanedDate) {
        if ("Active".equalsIgnoreCase(status)) {
            if (lastCleanedDate == null ||
                    lastCleanedDate.isBefore(LocalDate.now().minusDays(30))) {
                throw new BusinessException(
                        "Equipment cannot be marked Active if not cleaned within last 30 days."
                );
            }
        }
    }

    // ✅ GET ALL
    public List<EquipmentResponse> getAll() {
        return equipmentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ✅ CREATE
    public EquipmentResponse create(Equipment equipment, Long typeId) {

        EquipmentType type = equipmentTypeRepository.findById(typeId)
                .orElseThrow(() -> new EntityNotFoundException("Equipment type not found"));

        validateActiveStatus(equipment.getStatus(), equipment.getLastCleanedDate());

        equipment.setType(type);

        Equipment saved = equipmentRepository.save(equipment);
        return toResponse(saved);
    }

    // ✅ UPDATE
    public EquipmentResponse update(Long id, Equipment updatedEquipment, Long typeId) {

        Equipment existing = equipmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipment not found"));

        EquipmentType type = equipmentTypeRepository.findById(typeId)
                .orElseThrow(() -> new EntityNotFoundException("Equipment type not found"));

        existing.setName(updatedEquipment.getName());
        existing.setStatus(updatedEquipment.getStatus());
        existing.setLastCleanedDate(updatedEquipment.getLastCleanedDate());
        existing.setType(type);

        validateActiveStatus(existing.getStatus(), existing.getLastCleanedDate());

        Equipment saved = equipmentRepository.save(existing);
        return toResponse(saved);
    }

    // ✅ DELETE
    public void delete(Long id) {
        if (!equipmentRepository.existsById(id)) {
            throw new EntityNotFoundException("Equipment not found");
        }
        equipmentRepository.deleteById(id);
    }
}