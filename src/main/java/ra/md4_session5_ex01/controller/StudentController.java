package ra.md4_session5_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.md4_session5_ex01.model.Student;
import ra.md4_session5_ex01.service.StudentService;

import java.util.List;

@Controller
@RequestMapping("/students")

public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("students", studentService.getStudents());
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add";
    }

    @PostMapping("/add")
    public String processAddForm(@ModelAttribute("student") Student student) {
        studentService.addStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "edit";
    }

    @PostMapping("/edit")
    public String processEditForm(@ModelAttribute("student") Student student) {
        studentService.updateStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
    @GetMapping("/search")
    public String search(@RequestParam("keyWord") String keyWord, @RequestParam("sortBy") int sortBy, Model model) {
        List<Student> students = studentService.getStudentsByNameOrEmail(keyWord, sortBy);
        model.addAttribute("students", students);
        model.addAttribute("keyWord", keyWord);
        model.addAttribute("sortBy", sortBy);
        return "list";
    }
}
