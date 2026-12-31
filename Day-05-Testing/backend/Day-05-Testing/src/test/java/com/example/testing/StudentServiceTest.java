package com.example.testing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
 @Mock StudentRepository repository;
 @InjectMocks StudentService service;

 @Test void createStudentReturnsSavedStudent(){
  Student input=new Student("Asha","CSE","asha@example.com",91);
  Student saved=new Student("Asha","CSE","asha@example.com",91);
  when(repository.save(input)).thenReturn(saved);
  assertEquals("Asha",service.save(input).getStudentName());
  verify(repository).save(input);
 }
 @Test void retrieveStudentsReturnsAll(){
  when(repository.findAll()).thenReturn(List.of(new Student("Asha","CSE","asha@example.com",91)));
  assertEquals(1,service.findAll().size());
 }
 @Test void retrieveMissingStudentIsEmpty(){
  when(repository.findById(99L)).thenReturn(Optional.empty());
  assertTrue(service.findById(99L).isEmpty());
 }
 @Test void deleteStudentCallsRepository(){
  service.delete(7L);
  verify(repository).deleteById(7L);
 }
}
