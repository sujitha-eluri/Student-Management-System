package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentService() {
        // Sample records make GET /students useful immediately after startup.
        addStudent(new Student(null, "Aarav Sharma", "Computer Science", "aarav@example.com", 86.5));
        addStudent(new Student(null, "Meera Reddy", "Information Technology", "meera@example.com", 91.0));
    }

    public List<Student> getAllStudents() {
        List<Student> result = new ArrayList<>(students.values());
        result.sort(Comparator.comparing(Student::getStudentId));
        return result;
    }

    public Optional<Student> getStudentById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student addStudent(Student student) {
        Long id = nextId.getAndIncrement();
        student.setStudentId(id);
        students.put(id, student);
        return student;
    }

    public Optional<Student> updateStudent(Long id, Student updatedStudent) {
        if (!students.containsKey(id)) {
            return Optional.empty();
        }
        updatedStudent.setStudentId(id);
        students.put(id, updatedStudent);
        return Optional.of(updatedStudent);
    }

    public boolean deleteStudent(Long id) {
        return students.remove(id) != null;
    }
}
