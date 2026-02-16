package com.example.studentportal.service.impl;

import com.example.studentportal.entity.Notice;
import com.example.studentportal.exception.ResourceNotFoundException;
import com.example.studentportal.repository.NoticeRepository;
import com.example.studentportal.service.NoticeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeServiceImpl(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    @Override
    public List<Notice> listAll() {
        return noticeRepository.findAll();
    }

    @Override
    public Notice create(Notice notice) {
        return noticeRepository.save(notice);
    }

    @Override
    public void delete(Long id) {
        if (!noticeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Notice not found");
        }
        noticeRepository.deleteById(id);
    }
}
