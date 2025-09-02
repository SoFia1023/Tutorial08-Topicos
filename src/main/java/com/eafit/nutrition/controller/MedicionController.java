package com.eafit.nutrition.controller;

import com.eafit.nutrition.model.Medicion;
import com.eafit.nutrition.service.MedicionServiceConstructor;
import com.eafit.nutrition.service.MedicionServiceAutowired;
import com.eafit.nutrition.service.MedicionServiceSetter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionController {

    private final MedicionServiceConstructor constructorService;

    @Autowired
    private MedicionServiceAutowired autowiredService;

    private MedicionServiceSetter setterService;

    public MedicionController(MedicionServiceConstructor constructorService) {
        this.constructorService = constructorService;
    }

    @Autowired
    public void setSetterService(MedicionServiceSetter setterService) {
        this.setterService = setterService;
    }

    // Listas por cada servicio 
    @GetMapping("/constructor")
    public ResponseEntity<List<Medicion>> listConstructor() {
        return ResponseEntity.ok(constructorService.findAll());
    }

    @GetMapping("/autowired")
    public ResponseEntity<List<Medicion>> listAutowired() {
        return ResponseEntity.ok(autowiredService.findAll());
    }

    @GetMapping("/setter")
    public ResponseEntity<List<Medicion>> listSetter() {
        return ResponseEntity.ok(setterService.findAll());
    }

    // Comparación por id 
    @GetMapping("/compare/{id}")
    public ResponseEntity<Map<String, Object>> compareById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("constructorService", constructorService.findById(id).orElse(null));
        response.put("autowiredService", autowiredService.findById(id).orElse(null));
        response.put("setterService", setterService.findById(id).orElse(null));
        return ResponseEntity.ok(response);
    }

    // Crear medición (POST) usando el servicio por constructor
    @PostMapping("/constructor/paciente/{pacienteId}/nutricionista/{nutricionistaId}")
    public ResponseEntity<Medicion> createMedicion(
            @PathVariable Long pacienteId,
            @PathVariable Long nutricionistaId,
            @RequestBody Medicion medicion) {
        Medicion created = constructorService.createMedicion(pacienteId, nutricionistaId, medicion);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Comparar última medición por pacienteId 
    @GetMapping("/compare/paciente/{pacienteId}/ultima-medicion")
    public ResponseEntity<Map<String, Object>> compareLast(@PathVariable Long pacienteId) {
        Map<String, Object> response = new HashMap<>();
        response.put("constructorService", constructorService.findLastByPaciente(pacienteId).orElse(null));
        response.put("autowiredService", autowiredService.findLastByPaciente(pacienteId).orElse(null));
        response.put("setterService", setterService.findLastByPaciente(pacienteId).orElse(null));
        return ResponseEntity.ok(response);
    }
}
