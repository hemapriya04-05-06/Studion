package com.example.studentportal.controller;

import com.example.studentportal.entity.StudyMaterial;
import com.example.studentportal.service.MaterialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materials")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public ResponseEntity<List<StudyMaterial>> list() {
        return ResponseEntity.ok(materialService.listAll());
    }

    @PostMapping
    public ResponseEntity<StudyMaterial> create(@RequestBody StudyMaterial material) {
        StudyMaterial m = materialService.create(material);
        return new ResponseEntity<>(m, HttpStatus.CREATED);
    }
}
