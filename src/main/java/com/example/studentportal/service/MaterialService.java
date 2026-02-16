package com.example.studentportal.service;

import com.example.studentportal.entity.StudyMaterial;

import java.util.List;

public interface MaterialService {
    StudyMaterial create(StudyMaterial material);
    List<StudyMaterial> listAll();
}
