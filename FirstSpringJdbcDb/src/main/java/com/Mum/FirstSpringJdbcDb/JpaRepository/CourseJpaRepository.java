package com.Mum.FirstSpringJdbcDb.JpaRepository;

import com.Mum.FirstSpringJdbcDb.Course.Course;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class CourseJpaRepository {
//    @Autowired
//    private EntityManager manager;
//    public void insert(Course course){
//        manager.merge(course);
//   }
//    
//    public Course findId(int id){
//    	return manager.find(Course.class, id);
//    }
//    
//    public void delete(int id){
//     var course = manager.find(Course.class, id);
//      manager.remove(course);
//  }
}
