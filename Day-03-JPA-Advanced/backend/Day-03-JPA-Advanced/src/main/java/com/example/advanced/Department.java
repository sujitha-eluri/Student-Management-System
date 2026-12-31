package com.example.advanced;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name;
 @OneToMany(mappedBy="departmentEntity") private List<Student> students=new ArrayList<>();
 public Department(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public List<Student> getStudents(){return students;} public void setStudents(List<Student> v){students=v;}
}
