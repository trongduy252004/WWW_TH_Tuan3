package com.example.student_crud.service;

import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.StudentRepository;
import com.example.student_crud.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.HashSet;

@Service
public class StudentService {
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;

    public StudentService(StudentRepository studentRepo, SubjectRepository subjectRepo) {
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
    }

    public List<Student> getAll() { return studentRepo.findAll(); }
    public Student save(Student s) { return studentRepo.save(s); }
    public Student getById(Integer id) { return studentRepo.findById(id).orElse(null); }
    public void delete(Integer id) { studentRepo.deleteById(id); }

    public List<Student> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAll();
        return studentRepo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
    }

    // Cập nhật đăng ký môn học
    public void updateEnrollment(Integer studentId, List<Integer> subjectIds) {
        Student st = studentRepo.findById(studentId).orElseThrow();
        Set<Subject> newSet = new HashSet<>(subjectRepo.findAllById(subjectIds));
        st.setSubjects(newSet);
        studentRepo.save(st);
    }
}
