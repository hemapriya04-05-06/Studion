package com.example.studentportal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class StudyMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;

    private String fileUrl;

    private LocalDateTime uploadedAt;

    public StudyMaterial() {
    }

    public StudyMaterial(Long id, String subject, String fileUrl, LocalDateTime uploadedAt) {
        this.id = id;
        this.subject = subject;
        this.fileUrl = fileUrl;
        this.uploadedAt = uploadedAt;
    }

    @PrePersist
    public void prePersist() {
        if (uploadedAt == null) uploadedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}
