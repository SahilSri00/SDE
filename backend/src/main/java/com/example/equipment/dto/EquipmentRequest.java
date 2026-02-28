package com.example.equipment.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EquipmentRequest {

    private String name;
    private String status;
    private LocalDate lastCleanedDate;
    private Long typeId;
}