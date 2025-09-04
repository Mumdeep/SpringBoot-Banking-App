package com.Mum.FirstSpringJdbcDb.Repository;

import com.Mum.FirstSpringJdbcDb.Course.Course;
import com.Mum.FirstSpringJdbcDb.DataJpaRepository.CourseDataJpaRepository;
import com.Mum.FirstSpringJdbcDb.JpaRepository.CourseJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseCommandLineRunner implements CommandLineRunner {

    @Autowired
    private CourseDataJpaRepository repository;

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Course(1,"Python", " Tushar Goyal"));
        repository.save(new Course(2,"Spring", " Ayushman Jha"));
        repository.save(new Course(3,"JavaScript", " Pranjal Dhar"));
        repository.save(new Course(4,"Mysql", " Tushar Goyal"));
        repository.save(new Course(5,"Core Java", "Kajal Kumawat"));

        repository.deleteById(4);
       
        System.out.println(repository.findBytrainerName("Ayushman Jha"));
//        Course updateQuery = repository.findId(5);
//        updateQuery.setCourseName("Java");
//        updateQuery.setTrainerName("Prasun");

//        repository.update(updateQuery);
//
        System.out.println(repository.findById(1));

    }
}
