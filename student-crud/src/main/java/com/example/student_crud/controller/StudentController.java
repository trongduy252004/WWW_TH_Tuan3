package com.example.student_crud.controller;

import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.service.StudentService;
import com.example.student_crud.service.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final SubjectService subjectService;

    public StudentController(StudentService studentService, SubjectService subjectService) {
        this.studentService = studentService;
        this.subjectService = subjectService;
    }

    // List + Search
    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("students", studentService.search(q));
        model.addAttribute("q", q);
        return "students";
    }

    // Show create form
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    // Save (Create/Update)
    @PostMapping("/save")
    public String save(Student student) {
        studentService.save(student);
        return "redirect:/students";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        studentService.delete(id);
        return "redirect:/students";
    }

    // -------- ENROLLMENT (Đăng ký môn) --------

    // Hiện form đăng ký môn cho 1 sinh viên
    @GetMapping("/{id}/enroll")
    public String enrollForm(@PathVariable Integer id, Model model) {
        Student st = studentService.getById(id);
        List<Subject> allSubjects = subjectService.getAll();
        model.addAttribute("student", st);
        model.addAttribute("allSubjects", allSubjects);
        return "enroll-form";
    }

    // Nhận danh sách subjectIds và cập nhật đăng ký
    @PostMapping("/{id}/enroll")
    public String enrollSubmit(@PathVariable Integer id, @RequestParam(value = "subjectIds", required = false) List<Integer> subjectIds) {
        if (subjectIds == null) subjectIds = List.of(); // trường hợp bỏ chọn hết
        studentService.updateEnrollment(id, subjectIds);
        return "redirect:/students";
    }
}



