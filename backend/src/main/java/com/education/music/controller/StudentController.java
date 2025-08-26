package com.education.music.controller;

import com.education.music.entity.ExamScore;
import com.education.music.entity.Student;
import com.education.music.repository.ExamScoreRepository;
import com.education.music.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class StudentController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private ExamScoreRepository examScoreRepository;
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/{id}/scores")
    public ResponseEntity<?> getStudentScores(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            List<ExamScore> scores = examScoreRepository.findByStudentOrderByExamDateAsc(student.get());
            return ResponseEntity.ok(scores);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}