package com.students.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.students.Entity.Student;

public interface StudentRepository  extends JpaRepository<Student, Integer>{

}
