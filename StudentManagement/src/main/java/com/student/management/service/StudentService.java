package com.student.management.service;

import com.student.management.entity.Student;
import java.util.List;

public interface StudentService  {
    // a service interface layer to provide services to other for loose coupling
    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student addStudent(Student student);

    void deleteStudent(Long id);

    Student updateStudent(Long id, Student student);
}
