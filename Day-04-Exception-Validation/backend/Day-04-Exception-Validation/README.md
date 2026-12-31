# Day 04 – Exception Handling and REST API Validation

This exercise provides the requested custom exception classes, a global `@RestControllerAdvice`, and a validated request DTO using `@NotBlank`, `@Email`, `@DecimalMin`, and `@DecimalMax`.

Add `spring-boot-starter-validation` to the service `pom.xml`, then annotate controller request bodies with `@Valid`. Example:
`public Student create(@Valid @RequestBody StudentRequest request)`.
