package com.example.student;
import org.springframework.web.bind.annotation.*;
import java.util.*; import java.util.concurrent.*;
@RestController @RequestMapping("/api/students")
public class StudentController {
 private final Map<Long,Student> data=new ConcurrentHashMap<>(); private long nextId=1;
 @GetMapping public Collection<Student> all(){return data.values();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return Optional.ofNullable(data.get(id)).orElseThrow();}
 @PostMapping public synchronized Student create(@RequestBody Student s){s.id=nextId++;data.put(s.id,s);return s;}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody Student s){s.id=id;data.put(id,s);return s;}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){data.remove(id);}
 public static class Student { public Long id; public String name,department,email; public double marks; }
}
