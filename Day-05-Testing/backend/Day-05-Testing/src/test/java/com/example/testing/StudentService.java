package com.example.testing;
import java.util.*;
class StudentService {
 private final StudentRepository repository;
 StudentService(StudentRepository repository){this.repository=repository;}
 Student save(Student s){return repository.save(s);}
 List<Student> findAll(){return repository.findAll();}
 Optional<Student> findById(Long id){return repository.findById(id);}
 void delete(Long id){repository.deleteById(id);}
}
