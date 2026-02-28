package com.example.equipment.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MaintenanceRequest {

    private Long equipmentId;
    private LocalDate maintenanceDate;
    private String notes;
    private String performedBy;
}