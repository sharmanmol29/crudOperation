package com.WebDev.CRUD.Operations.controller;
import com.WebDev.CRUD.Operations.entity.Student;
import com.WebDev.CRUD.Operations.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController
{
    private final StudentService service;
    public StudentController(StudentService service)
    {
        this.service=service;
    }

    @PostMapping
    public Student createSTudent(@RequestBody Student student)
    {
        return service.createStudent(student);
    }

    @GetMapping
    public List<Student> getALlStudents()
    {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentbyId(@PathVariable Long id)
    {
        return service.getStudentById(id);
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student)
    {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id)
    {
        service.deleteStudent(id);
        return "Student deleted successfully";
    }

}
