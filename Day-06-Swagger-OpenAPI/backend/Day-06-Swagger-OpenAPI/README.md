# Day 06 – API Documentation using OpenAPI

Add this dependency to the Spring Boot service `pom.xml`:

```xml
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
  <version>2.8.6</version>
</dependency>
```

Run the service and open:
- OpenAPI JSON: `/v3/api-docs`
- Swagger UI: `/swagger-ui.html`

Document controller methods with `@Operation(summary = "...")`, `@ApiResponse`, `@Parameter`, and schema annotations where useful. Exercise: open Swagger UI and execute GET, POST, PUT and DELETE endpoints.
