package com.example.studentportal.controller;

import com.example.studentportal.entity.Complaint;
import com.example.studentportal.service.ComplaintService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping
    public ResponseEntity<Complaint> create(@RequestBody Complaint complaint) {
        Complaint c = complaintService.create(complaint);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Complaint>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(complaintService.findByUserId(userId));
    }
}
