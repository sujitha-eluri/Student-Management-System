# Resilience4J Circuit Breaker Exercise

Add `spring-cloud-starter-circuitbreaker-resilience4j` to the Student Service and enable a circuit breaker on a service-to-service call. Example application properties:

```properties
resilience4j.circuitbreaker.instances.courseService.sliding-window-size=5
resilience4j.circuitbreaker.instances.courseService.failure-rate-threshold=50
resilience4j.circuitbreaker.instances.courseService.wait-duration-in-open-state=10s
```

Use `@CircuitBreaker(name="courseService", fallbackMethod="courseFallback")` on the method that calls Course Service. The fallback method must accept the same arguments plus a `Throwable` and return a compatible response. Test CLOSED, OPEN and HALF_OPEN by stopping/restarting Course Service and sending repeated calls.
