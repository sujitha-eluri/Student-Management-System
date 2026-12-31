package com.example.validation;
import jakarta.validation.constraints.*;
public class StudentRequest {
 @NotBlank private String studentName;
 @NotBlank private String department;
 @Email @NotBlank private String email;
 @DecimalMin("0.0") @DecimalMax("100.0") private double marks;
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public double getMarks(){return marks;} public void setMarks(double v){marks=v;}
}
