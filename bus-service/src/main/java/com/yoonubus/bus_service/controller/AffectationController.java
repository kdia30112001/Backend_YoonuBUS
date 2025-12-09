package com.yoonubus.bus_service.controller;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.CreateAffectationRequest;
import com.yoonubus.bus_service.services.AffectationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
public class AffectationController {

    private final AffectationService affectationService;

    @PostMapping
    public ResponseEntity<AffectationDto> create(@Valid @RequestBody CreateAffectationRequest request) {
        return ResponseEntity.ok(affectationService.create(request));
    }

    @GetMapping("/actives")
    public List<AffectationDto> getActives() {
        return affectationService.getActives();
    }
}
