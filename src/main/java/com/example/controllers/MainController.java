package com.example.controllers;

import com.example.models.Student;
import com.example.models.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    @Autowired
    StudentRepo studentRepo;

    //  الصفحة الرئيسية 
    @RequestMapping("/")
    public String index() {
        return "redirect:/students";
    }

    //  عرض كل الطلاب 
    @GetMapping("/students")
    public String showAll(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("student", new Student());
        return "students";
    }

    //  إضافة طالب 
    @PostMapping("/students/add")
    public String addStudent(@ModelAttribute Student student) {
        studentRepo.save(student);
        return "redirect:/students";
    }

    // تحميل بيانات طالب للتعديل 
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        model.addAttribute("student", student);
        model.addAttribute("students", studentRepo.findAll());
        return "students";
    }

    // حفظ التعديل 
    @PostMapping("/students/update")
    public String updateStudent(@ModelAttribute Student student) {
        studentRepo.save(student);
        return "redirect:/students";
    }

    //  حذف طالب 
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentRepo.deleteById(id);
        return "redirect:/students";
    }
}

