package com.example.course_mgt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.course_mgt.entity.Course;
import com.example.course_mgt.service.CourseService;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "http://127.0.0.1:5500") //allow front-end calls
public class CourseController {

	@Autowired
	private  CourseService service;
	
	@GetMapping("/getCourse")
	public List<Course> getAllCourse(){
		return service.getAllCourse();
		
	}
	
	@PostMapping("/insertCourse")
	public Course addCourse(@RequestBody Course course) {
		return service.addCourse(course);
	}
	
	@PutMapping("/updateCourse/{id}")
	public Course updateCourse(@RequestBody Course course,@PathVariable Long id) {
		return service.updateCourse(course,id);
	}
	
	@DeleteMapping("/deleteCourse/{id}")
	public void deleteCourse(@PathVariable Long id) {
		service.deleteCourse(id);
	}
}
