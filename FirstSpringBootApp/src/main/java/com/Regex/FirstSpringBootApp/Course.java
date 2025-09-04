package com.Regex.FirstSpringBootApp;

public class Course {

	private int courseId;
	private String courseName;
	private String teacher;
	
	
	
	public Course(int courseId, String courseName, String teacher) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.teacher = teacher;
	}



	public int getCourseId() {
		return courseId;
	}



	public String getCourseName() {
		return courseName;
	}



	public String getTeacher() {
		return teacher;
	}



	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", teacher=" + teacher + "]";
	}
	
	
}
