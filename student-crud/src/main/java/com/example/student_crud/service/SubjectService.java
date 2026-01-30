package com.example.student_crud.service;

import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository repo;
    public SubjectService(SubjectRepository repo) { this.repo = repo; }

    public List<Subject> getAll() { return repo.findAll(); }
    public Subject save(Subject s) { return repo.save(s); }
    public Subject getById(Integer id) { return repo.findById(id).orElse(null); }
    public void delete(Integer id) { repo.deleteById(id); }

    public List<Subject> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAll();
        return repo.findByTitleContainingIgnoreCaseOrCodeContainingIgnoreCase(keyword, keyword);
    }
}