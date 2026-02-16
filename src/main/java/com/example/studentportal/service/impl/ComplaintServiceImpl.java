package com.example.studentportal.service.impl;

import com.example.studentportal.entity.Complaint;
import com.example.studentportal.entity.User;
import com.example.studentportal.exception.ResourceNotFoundException;
import com.example.studentportal.repository.ComplaintRepository;
import com.example.studentportal.repository.UserRepository;
import com.example.studentportal.service.ComplaintService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;

    public ComplaintServiceImpl(ComplaintRepository complaintRepository, UserRepository userRepository) {
        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Complaint create(Complaint complaint) {
        if (complaint.getUser() == null || complaint.getUser().getId() == null) {
            throw new ResourceNotFoundException("User reference missing");
        }
        User u = userRepository.findById(complaint.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        complaint.setUser(u);
        return complaintRepository.save(complaint);
    }

    @Override
    public List<Complaint> findByUserId(Long userId) {
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return complaintRepository.findByUser(u);
    }
}
