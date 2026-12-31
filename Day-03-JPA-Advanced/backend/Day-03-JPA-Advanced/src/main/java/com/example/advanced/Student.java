package com.example.advanced;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="advanced_students")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String department;
    private String email;
    private double marks;

    @OneToOne(cascade=CascadeType.ALL)
    private Address address;

    @ManyToOne
    private Department departmentEntity;

    @ManyToMany
    @JoinTable(name="student_courses",
        joinColumns=@JoinColumn(name="student_id"),
        inverseJoinColumns=@JoinColumn(name="course_id"))
    private Set<Course> courses = new HashSet<>();

    public Student() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public double getMarks(){return marks;} public void setMarks(double v){marks=v;}
    public Address getAddress(){return address;} public void setAddress(Address v){address=v;}
    public Department getDepartmentEntity(){return departmentEntity;} public void setDepartmentEntity(Department v){departmentEntity=v;}
    public Set<Course> getCourses(){return courses;} public void setCourses(Set<Course> v){courses=v;}
}
