package com.react.springboot;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public  class StudentService implements StudentInterface{

	@Autowired
	StudentDAO sd;
	
	@Override
	public List<Student> getStudents() {
	
		return  sd.findAll();
	}
	


	@Override
	public Student addStudent(Student student) {
//		student.setId(null);
		sd.save(student);
		return student;
	}

	@Override
	public Student updateStudent(Student student) {
		sd.save(student);
		return student;
	}
//
////	@Override
////	public Student deleteStudent(Long sid) {
////		Student s = sd.getById(sid);
////		sd.delete(s);
////		return s;
////	}
////
////
////
////	@Override
////	public Student getStudent(Long sid) {
////		
////		return sd.getById(sid);
////	}

	@Override
	public Student deleteStudent(Long sid) {

	    Student student = sd.findById(sid)
	            .orElseThrow(() ->
	                    new EntityNotFoundException(
	                            "Student not found with ID : " + sid));

	    sd.delete(student);

	    return student;
	}

	@Override
	public Student getStudent(Long sid) {

	    return sd.findById(sid)
	            .orElseThrow(() ->
	                    new EntityNotFoundException(
	                            "Student not found with ID : " + sid));
	}
}
