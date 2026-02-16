package com.example.studentportal.repository;

import com.example.studentportal.entity.GpaRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GpaRecordRepository extends JpaRepository<GpaRecord, Long> {
}
