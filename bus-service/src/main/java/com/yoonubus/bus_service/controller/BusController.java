package com.yoonubus.bus_service.controller;

import com.yoonubus.bus_service.dto.BusDto;
import com.yoonubus.bus_service.services.BusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bus")
@RequiredArgsConstructor
public class BusController {

    private final BusService busService;

    @PostMapping
    public ResponseEntity<BusDto> create(@Valid @RequestBody BusDto dto) {
        return ResponseEntity.ok(busService.create(dto));
    }

    @GetMapping
    public List<BusDto> getAll() {
        return busService.getAll();
    }

    @GetMapping("/{id}")
    public BusDto get(@PathVariable Long id) {
        return busService.get(id);
    }

    @PutMapping("/{id}")
    public BusDto update(@PathVariable Long id, @Valid @RequestBody BusDto dto) {
        return busService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        busService.delete(id);
    }
}
