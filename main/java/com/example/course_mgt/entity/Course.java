package com.example.course_mgt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity   // to create a table
@Data     // to avoid getters and setters
@NoArgsConstructor  // to avoid no args constructor
@AllArgsConstructor  // to avoid all args cons
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String courseName;
	private String schedule;
	private int enrollments;
}


