package com.WebDev.CRUD.Operations.service;
import com.WebDev.CRUD.Operations.entity.Student;
import com.WebDev.CRUD.Operations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService
{
    private final StudentRepository repo;
    public StudentServiceImpl(StudentRepository repo)
    {
        this.repo=repo;
    }

    @Override
    public Student createStudent(Student student) {
        return repo.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with Id"+id));
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing =getStudentById(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        return repo.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing =getStudentById(id);
        repo.delete(existing);
    }
}
