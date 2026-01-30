package com.example.student_crud.repository;

import com.example.student_crud.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    List<Subject> findByTitleContainingIgnoreCaseOrCodeContainingIgnoreCase(String title, String code);
}
