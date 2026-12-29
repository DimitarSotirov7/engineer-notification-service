# engineer-notification-service

A small Kafka consumer for learning Spring Kafka. It listens for new software engineers published by [spring-boot-demo](https://github.com/DimitarSotirov7/spring-boot-demo) and logs each one.

```
POST engineer -> spring-boot-demo -> Kafka topic -> engineer-notification-service -> log
```

## Stack

- Java 25, Spring Boot 4.2.1, Maven (wrapper included)
- Spring for Apache Kafka, Jackson

## Run it

1. In the `spring-boot-demo` folder, start Postgres and Kafka: `docker compose up -d`
2. In this folder, start the consumer: `./mvnw spring-boot:run`
3. Start `spring-boot-demo` and send a `POST` from its `requests.http`.

The consumer logs:

```
New engineer 1: Mitko (Java 25)
```

It has no web server, so there is no port to open.

## Message

| Part | Value |
|---|---|
| Topic | `software-engineer-created` |
| Key | Engineer id, as text |
| Value | `{"id":1,"name":"Mitko","techStack":"Java 25"}` |

The two projects share only this JSON format. Each has its own `EngineerCreatedEvent` record.

## Configuration

Settings are in `src/main/resources/application.properties`.

| Setting | Value | Meaning |
|---|---|---|
| `KAFKA_BOOTSTRAP_SERVERS` | `localhost:9092` by default | Broker address |
| `group-id` | `notification-service` | Kafka stores this service's offsets under this name |
| `auto-offset-reset` | `earliest` | A new group starts from the oldest message |

Messages sent while the service is stopped are received when it starts again.

## Code layout

Packages under `org.example.notification`:

| Package | Class | Role |
|---|---|---|
| (root) | `EngineerNotificationServiceApplication` | Starts the app |
| `messaging` | `EngineerCreatedEvent` | Message contract |
| `messaging.kafka` | `EngineerCreatedListener` | Receives and logs events |

## Not handled yet

A message that isn't valid JSON fails repeatedly and blocks its partition. There are no retries, dead-letter topic or duplicate checks yet.
