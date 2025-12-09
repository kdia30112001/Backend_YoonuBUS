package com.yoonubus.bus_service.controller;

import com.yoonubus.bus_service.dto.ChauffeurDto;
import com.yoonubus.bus_service.services.ChauffeurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/chauffeurs")
@RequiredArgsConstructor
public class ChauffeurController {

    private final ChauffeurService chauffeurService;

    @PostMapping
    public ResponseEntity<ChauffeurDto> create(@Valid @RequestBody ChauffeurDto dto) {
        return ResponseEntity.ok(chauffeurService.create(dto));
    }

    @GetMapping
    public List<ChauffeurDto> getAll() {
        return chauffeurService.getAll();
    }

    @GetMapping("/disponibles")
    public List<ChauffeurDto> getAvailable() {
        return chauffeurService.getAvailable();
    }

    @GetMapping("/{id}")
    public ChauffeurDto get(@PathVariable Long id) {
        return chauffeurService.get(id);
    }

    @PutMapping("/{id}")
    public ChauffeurDto update(@PathVariable Long id, @Valid @RequestBody ChauffeurDto dto) {
        return chauffeurService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        chauffeurService.delete(id);
    }
}
