package com.example.equipment.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class MaintenanceResponse {

    private Long id;
    private LocalDate maintenanceDate;
    private String notes;
    private String performedBy;
}