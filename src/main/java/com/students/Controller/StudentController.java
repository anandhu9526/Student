package com.students.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.students.Entity.Student;
import com.students.repository.StudentRepository;

@RestController
public class StudentController {
	
	@Autowired
	public StudentRepository repo;
	
	@GetMapping("/students")
	public List <Student> getAllStudents(){
		List<Student>students=repo.findAll();
		return students;
		
	}
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id) {
		Student student=repo.findById(id).get();
		return student;
		
	}
	@PostMapping("/students/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createStudent( @RequestBody Student student) {
		repo.save(student);
	}
	@PutMapping("/students/update/{id}")
	public Student updateStudent(@PathVariable int id ) {
	Student	student =repo.findById(id).get();
	student.setName("shana");
	student.setPercentage(920);
	repo.save(student);
	student.setName("abi");
	student.setPercentage(200);
	repo.save(student);
		return student;
		
	}
	
	@DeleteMapping("/students/delete/{id}")
		public void removeStudent(@PathVariable int id) {
		Student student=repo.findById(id).get();
		repo.delete(student);
	}
	@PatchMapping("/students/{id}")
	public Student patchStud(@PathVariable int id, @RequestBody Student student ) {
		
		return repo.save(student);
		}
	
	

}
