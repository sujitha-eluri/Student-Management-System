# Day 05 – JUnit and Mockito

The sample tests demonstrate `@Mock`, `@InjectMocks`, `when`, `thenReturn`, assertions and `verify` for create, list, missing-record retrieval and deletion.

Place these tests alongside the actual StudentService/Repository types in your Spring Boot project and adapt package names and method signatures. Add `spring-boot-starter-test` with test scope. For REST integration tests, use `@WebMvcTest` or `@SpringBootTest` with `@AutoConfigureMockMvc` and MockMvc.
