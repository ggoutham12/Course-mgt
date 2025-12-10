package com.example.course_mgt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.course_mgt.entity.Course;
import com.example.course_mgt.repo.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	private CourseRepo repo;
	
	public List<Course> getAllCourse(){
		return repo.findAll();
	}
	
	public Course addCourse(Course course) {
		return repo.save(course);
	}
	
	public Course updateCourse(Course course, Long id) {
		
//		if(course!=null) {
//			course.setId(id); course.setCourseName(course.getCourseName());
//			course.setSchedule(course.getSchedule());
//			course.setEnrollments(course.getEnrollments());
//		}
//		else {
//			System.out.println("No course Selected for Updation!");
//		}
//		
//		return repo.save(course);
		
		return repo.findById(id).map(c -> {
			c.setCourseName(course.getCourseName());
	        //c.setTrainer(course.getTrainer());
			c.setCourseName(course.getCourseName());
	        c.setSchedule(course.getSchedule());
	        c.setEnrollments(course.getEnrollments());
	        return repo.save(c);
		}).orElse(null);
	}
	
	public void deleteCourse(Long id) {
		repo.deleteById(id);
	}
}
