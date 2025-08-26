package com.education.music.repository;

import com.education.music.entity.ExamScore;
import com.education.music.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamScoreRepository extends JpaRepository<ExamScore, Long> {
    List<ExamScore> findByStudentOrderByExamDateAsc(Student student);
    List<ExamScore> findAllByOrderByExamDateAsc();
}