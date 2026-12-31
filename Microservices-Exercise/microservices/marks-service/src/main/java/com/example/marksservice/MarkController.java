package com.example.marksservice;
import org.springframework.web.bind.annotation.*; import java.util.*; import java.util.concurrent.*;
@RestController @RequestMapping("/api/marks")
public class MarkController {
 private final Map<Long,Mark> data=new ConcurrentHashMap<>(); private long nextId=1;
 @GetMapping public Collection<Mark> all(){return data.values();}
 @PostMapping public synchronized Mark create(@RequestBody Mark item){item.id=nextId++;data.put(item.id,item);return item;}
 @GetMapping("/{id}") public Mark one(@PathVariable Long id){return Optional.ofNullable(data.get(id)).orElseThrow();}
 public static class Mark { public Long id; public Long studentId; public String name; public double marks; }
}
