package com.example.onlinebusinessschoolbackend.service;

import com.example.onlinebusinessschoolbackend.model.Lecture;
import com.example.onlinebusinessschoolbackend.repository.LectureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LectureService {

    private final LectureRepository lectureRepository;

    public LectureService(LectureRepository lectureRepository) {
        this.lectureRepository = lectureRepository;
    }

    public List<Lecture> getLecturesByModuleId(int moduleId) {
        return lectureRepository.findLecturesByModuleId(moduleId);
    }

    public List<Lecture> getLecturesByCourseId(int courseId) {
        return lectureRepository.findLecturesByCourseId(courseId);
    }
}