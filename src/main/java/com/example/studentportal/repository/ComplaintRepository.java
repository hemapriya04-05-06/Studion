package com.example.studentportal.repository;

import com.example.studentportal.entity.Complaint;
import com.example.studentportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUser(User user);
}
