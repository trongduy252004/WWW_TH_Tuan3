package com.example.student_crud.controller;

import com.example.student_crud.model.Subject;
import com.example.student_crud.service.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {
    private final SubjectService service;
    public SubjectController(SubjectService service) { this.service = service; }

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("subjects", service.search(q));
        model.addAttribute("q", q);
        return "subjects";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subject-form";
    }

    @PostMapping("/save")
    public String save(Subject subject) {
        service.save(subject);
        return "redirect:/subjects";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/subjects";
    }
}