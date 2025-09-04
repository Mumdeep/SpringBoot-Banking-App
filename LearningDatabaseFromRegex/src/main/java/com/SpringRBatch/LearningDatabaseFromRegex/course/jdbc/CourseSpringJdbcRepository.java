package com.SpringRBatch.LearningDatabaseFromRegex.course.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CourseSpringJdbcRepository {
	
	private JdbcTemplate springJdbcTemplate;
	
	private static String Insert_Query = 
			"""
			insert into regex(id, course, teacher)
			values(01, 'Java Full Stack','Ayushmaan Jha')
			"""
			;
	
	public void insert() {
		springJdbcTemplate.update(Insert_Query);
	}
}
