package com.example.studentportal.service;

import com.example.studentportal.entity.Complaint;

import java.util.List;

public interface ComplaintService {
    Complaint create(Complaint complaint);
    List<Complaint> findByUserId(Long userId);
}
