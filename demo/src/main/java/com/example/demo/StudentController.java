package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private Long idCounter = 1L;

    @GetMapping("/")
    public String showStudents(Model model, @RequestParam(required = false) Long searchId) {
        List<Student> displayStudents;

        if (searchId != null) {
            Optional<Student> foundStudent = students.stream()
                    .filter(student -> student.getId().equals(searchId))
                    .findFirst();

            if (foundStudent.isPresent()) {
                displayStudents = List.of(foundStudent.get());
                model.addAttribute("searchMessage", "Found student with ID: " + searchId);
            } else {
                displayStudents = new ArrayList<>();
                model.addAttribute("searchMessage", "No student found with ID: " + searchId);
            }
        } else {
            displayStudents = students;
        }

        model.addAttribute("students", displayStudents);
        model.addAttribute("newStudent", new Student());
        model.addAttribute("searchId", searchId);
        return "students";
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student newStudent) {
        newStudent.setId(idCounter++);
        students.add(newStudent);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        students.removeIf(student -> student.getId().equals(id));
        return "redirect:/";
    }

    @GetMapping("/clear")
    public String clearSearch() {
        return "redirect:/";
    }
}