package com.react.springboot;

import java.util.List;

public interface StudentInterface {

	public List<Student> getStudents();
	public Student getStudent(Long sid);
	public Student addStudent(Student student);
	public Student updateStudent(Student student);
	public Student deleteStudent(Long sid);
}
