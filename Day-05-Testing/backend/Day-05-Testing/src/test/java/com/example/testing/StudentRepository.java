package com.example.testing;
import java.util.*;
interface StudentRepository {
 Student save(Student s); List<Student> findAll(); Optional<Student> findById(Long id); void deleteById(Long id);
}
