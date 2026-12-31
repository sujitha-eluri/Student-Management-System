package com.example.advanced;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface StudentRepository extends JpaRepository<Student,Long> {
 List<Student> findByDepartment(String department);
 List<Student> findByStudentName(String studentName);
 List<Student> findByMarksGreaterThan(double marks);
 Page<Student> findByDepartment(String department, Pageable pageable);
 @Query("select s from Student s where s.marks >= :minimum order by s.marks desc")
 List<Student> findHighPerformers(@Param("minimum") double minimum);
}
