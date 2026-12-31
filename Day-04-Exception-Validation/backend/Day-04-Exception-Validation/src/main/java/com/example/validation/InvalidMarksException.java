package com.example.validation;
public class InvalidMarksException extends RuntimeException {
 public InvalidMarksException(){super("Marks must be between 0 and 100");}
}
