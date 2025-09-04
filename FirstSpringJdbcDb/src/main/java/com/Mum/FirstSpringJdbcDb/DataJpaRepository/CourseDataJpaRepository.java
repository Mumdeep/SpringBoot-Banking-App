package com.Mum.FirstSpringJdbcDb.DataJpaRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Mum.FirstSpringJdbcDb.Course.Course;
@Repository
public interface CourseDataJpaRepository extends JpaRepository<Course,Integer> {
List<Course>findBytrainerName(String name);

}
