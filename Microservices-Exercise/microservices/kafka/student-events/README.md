# Apache Kafka – student-events topic

Add `spring-kafka` to the Student Service. Start a Kafka broker, then create the topic:

```bash
kafka-topics.sh --create --topic student-events --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

Producer example:

```java
@Service
public class StudentEventProducer {
  private final KafkaTemplate<String, String> kafka;
  public StudentEventProducer(KafkaTemplate<String, String> kafka) { this.kafka = kafka; }
  public void publish(String json) { kafka.send("student-events", json); }
}
```

Consumer example:

```java
@Component
public class StudentEventConsumer {
  @KafkaListener(topics="student-events", groupId="marks-service")
  public void receive(String event) { System.out.println("Student event: " + event); }
}
```

Set `spring.kafka.bootstrap-servers=localhost:9092`. Publish a student registration event and verify the consumer output in another service.
