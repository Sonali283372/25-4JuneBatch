package com.student.management.service;


import com.student.management.entity.Student;
import com.student.management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    // adding dependency injection of repository
    private StudentRepository studentRepository;
    // constructor based injection
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll(); //findAll() returns list of the <Entity>
    }
    @Override
    public Student getStudentById(Long id){ // get a reference student by id
        return studentRepository.getReferenceById(id);
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public Student updateStudent(Long id , Student student) { // edit and update student if exist otherwise add new
        return studentRepository.save(student);
    }
}
