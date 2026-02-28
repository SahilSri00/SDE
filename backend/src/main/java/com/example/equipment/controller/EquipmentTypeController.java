package com.example.equipment.controller;

import com.example.equipment.entity.EquipmentType;
import com.example.equipment.repository.EquipmentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment-types")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class EquipmentTypeController {

    private final EquipmentTypeRepository equipmentTypeRepository;

    @GetMapping
    public List<EquipmentType> getAllTypes() {
        return equipmentTypeRepository.findAll();
    }
}