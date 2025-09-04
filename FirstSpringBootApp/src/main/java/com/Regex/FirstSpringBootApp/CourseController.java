package com.Regex.FirstSpringBootApp;

import java.util.Arrays;
import java.util.List;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
     
	@RequestMapping("/Course")
	public List<Course>retrieveAllCourses(){
		return Arrays.asList(
				new Course(1, "Java Full Stack","Kajal Kumawat"),
				new Course(2,"Data Science","Saurabh Soni"),
				new Course(3,"Spring","Ayushmaan"),
				new Course(4,"Python","Tushar"),
				new Course(5,"JavaScript","Saurabh"),
				new Course(6,"React","Kuldeep")
				);
	}
}
