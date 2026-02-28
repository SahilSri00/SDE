package com.example.equipment.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EquipmentResponse {

    private Long id;
    private String name;
    private String status;
    private LocalDate lastCleanedDate;

    private Long typeId;
    private String typeName;
}