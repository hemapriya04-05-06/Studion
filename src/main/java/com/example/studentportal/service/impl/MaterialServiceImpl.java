package com.example.studentportal.service.impl;

import com.example.studentportal.entity.StudyMaterial;
import com.example.studentportal.repository.StudyMaterialRepository;
import com.example.studentportal.service.MaterialService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialServiceImpl implements MaterialService {

    private final StudyMaterialRepository repository;

    public MaterialServiceImpl(StudyMaterialRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudyMaterial create(StudyMaterial material) {
        return repository.save(material);
    }

    @Override
    public List<StudyMaterial> listAll() {
        return repository.findAll();
    }
}
