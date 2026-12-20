package com.wtn.marks_service.service;

import com.wtn.marks_service.model.Marks;
import com.wtn.marks_service.repository.MarksRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarksService {

    private final MarksRepository marksRepository;

    public MarksService(MarksRepository marksRepository) {
        this.marksRepository = marksRepository;
    }

    public Marks createMarks(Marks marks) {
        return marksRepository.save(marks);
    }

    public List<Marks> getAllMarks() {
        return marksRepository.findAll();
    }

    public Marks getMarksById(Long id) {
        return marksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marks not found with ID: " + id));
    }

    public List<Marks> getMarksByStudentId(Long studentId) {
        return marksRepository.findByStudentId(studentId);
    }

    public Marks updateMarks(Long id, Marks marks) {
        getMarksById(id);
        marks.setMarksId(id);
        return marksRepository.save(marks);
    }

    public void deleteMarks(Long id) {
        Marks existingMarks = getMarksById(id);
        marksRepository.delete(existingMarks);
    }
}