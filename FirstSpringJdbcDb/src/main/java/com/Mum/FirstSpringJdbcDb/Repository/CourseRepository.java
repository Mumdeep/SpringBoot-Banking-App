package com.Mum.FirstSpringJdbcDb.Repository;

import com.Mum.FirstSpringJdbcDb.Course.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepository {

//    @Autowired
//    private JdbcTemplate springJdbcTemplate;
//
//    private static  String Insert_Query =
//            """
//            insert into Course (id, courseName, trainerName) values (?, ?, ?)
//            """
//            ;
//    private static   String Delete_Query =
//            """
//            delete from Course where id = ?
//            """
//            ;
//     private static  String Select_Query =
//             """
//             select * from Course where id = ?
//             """
//             ;
//     private static  String Update_Query =
//             """
//             update Course set courseName = ?, trainerName = ? where id = ?
//             """
//             ;
//    public void insert(Course course){
//        springJdbcTemplate.update(Insert_Query, course.getId(),course.getCourseName(),course.getTrainerName());
//    }
//    public void delete(int id){
//        springJdbcTemplate.update(Delete_Query,id);
//    }
//    public Course findId(int id){
//       return  springJdbcTemplate.queryForObject(Select_Query, new BeanPropertyRowMapper<>(Course.class),id);
//    }
//    public void update(Course course){
//    springJdbcTemplate.update(Update_Query,course.getCourseName(),course.getTrainerName(),course.getId());
//    }

}
