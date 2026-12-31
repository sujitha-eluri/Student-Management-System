package com.example.advanced;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String courseName;
 @ManyToMany(mappedBy="courses") private Set<Student> students=new HashSet<>();
 public Course(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCourseName(){return courseName;} public void setCourseName(String v){courseName=v;}
 public Set<Student> getStudents(){return students;} public void setStudents(Set<Student> v){students=v;}
}
