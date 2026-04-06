package com.WebDev.CRUD.Operations.repository;
import com.WebDev.CRUD.Operations.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>
    {

    }
