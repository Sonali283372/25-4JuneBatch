package com.student.management.repository;

import com.student.management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

//@Repository // letting kno its Repository rather than default
public interface StudentRepository extends JpaRepository<Student,Long> {

}
