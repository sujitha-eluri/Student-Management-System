# Day 03 – Spring Data JPA Advanced Operations

Includes:
- `Pageable` and `Sort` support through Spring Data repository methods.
- Derived query methods: `findByDepartment`, `findByStudentName`, `findByMarksGreaterThan`.
- One-to-one Student–Address, one-to-many Department–Students and many-to-many Student–Course mappings.
- JPQL example `findHighPerformers`.

To add a paginated endpoint, inject `StudentRepository` and call:
`repository.findAll(PageRequest.of(page, size, Sort.by("studentName").ascending()))`.

Entity relationship note: for production, add validation, DTOs and careful JSON serialization (avoid serializing both sides of bidirectional relationships directly).
