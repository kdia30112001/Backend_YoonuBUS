package com.yoonubus.bus_service.dto;

import com.yoonubus.bus_service.enums.CategoriePermis;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PermisDto {
    private Long id;
    private String numero;
    private CategoriePermis categorie;
    private LocalDate dateDelivrance;
    private LocalDate dateExpiration;
}
