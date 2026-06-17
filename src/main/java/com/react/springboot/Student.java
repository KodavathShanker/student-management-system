package com.react.springboot;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@JsonIgnoreProperties({"HibernateLazyInitializer", "handler"})
@Entity
@Table(name = "student")
public class Student {
	
	String name;
	String course;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long sid;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public Long getId() {
		return sid;
	}
	public void setId(Long sid) {
		this.sid = sid;
	}
	
	

}
