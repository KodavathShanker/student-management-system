package com.react.springboot;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@Autowired
	StudentService studentservice;
	
	@GetMapping("/students")
	public List<Student> getStudent(){
		return studentservice.getStudents();
	}
	
	@GetMapping("/students/{sid}")
	public Student getStudent(@PathVariable Long sid) {
		return studentservice.getStudent(sid);
	}
	
	@PostMapping("/students")
	public Student postStudent(@RequestBody Student student) {
		return studentservice.addStudent(student);
		
	}
	
	@PutMapping("/students")
	public Student putStudent(@RequestBody Student student) {
		return studentservice.updateStudent(student);
	}
	
	@DeleteMapping("/students/{sid}")
	public Student deletStudent(@PathVariable Long sid) {
		return studentservice.deleteStudent(sid);
	}
}
