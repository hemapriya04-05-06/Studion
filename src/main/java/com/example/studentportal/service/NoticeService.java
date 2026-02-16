package com.example.studentportal.service;

import com.example.studentportal.entity.Notice;

import java.util.List;

public interface NoticeService {
    List<Notice> listAll();
    Notice create(Notice notice);
    void delete(Long id);
}
