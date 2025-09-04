package com.Mum.FirstSpringJdbcDb.Course;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;
@Entity
public class Course {
    @Id
    private int id;
    @Column
    private String courseName;
    @Column
    private String trainerName;

    public Course() {
    }

    public Course(int id, String courseName, String trainerName) {
        this.id = id;
        this.courseName = courseName;
        this.trainerName = trainerName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", trainerName='" + trainerName + '\'' +
                '}';
    }
}
