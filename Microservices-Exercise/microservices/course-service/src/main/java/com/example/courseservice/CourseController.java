package com.example.courseservice;
import org.springframework.web.bind.annotation.*; import java.util.*; import java.util.concurrent.*;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final Map<Long,Course> data=new ConcurrentHashMap<>(); private long nextId=1;
 @GetMapping public Collection<Course> all(){return data.values();}
 @PostMapping public synchronized Course create(@RequestBody Course item){item.id=nextId++;data.put(item.id,item);return item;}
 @GetMapping("/{id}") public Course one(@PathVariable Long id){return Optional.ofNullable(data.get(id)).orElseThrow();}
 public static class Course { public Long id; public Long studentId; public String name; public double marks; }
}
