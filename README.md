# STOMP WebSocket — Spring Boot

Real-time messaging server using WebSocket with STOMP protocol and SockJS fallback transport.

## Architecture

```
HTML Client (port 5500)
        |
        |  SockJS / WebSocket
        v
Spring Boot Server (port 8080)
        |
  /app/send  ──►  ChatController  ──►  /topic/messages
                                              |
                                       Subscribed clients
```

- Clients send messages to `/app/send`.
- The server broadcasts every message to all subscribers on `/topic/messages`.

## Tech Stack

| Technology | Version |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.6 |
| Spring WebSocket + STOMP | (managed by Boot) |
| SockJS | (managed by Boot) |
| Lombok | 1.18.30 |

## Prerequisites

- JDK 21+
- Maven 3.9+ (or use the included `mvnw` wrapper)

## Running the Server

```bash
./mvnw spring-boot:run
```

The server starts on **http://localhost:8080** (configurable via `SERVER_PORT` environment variable).

## WebSocket Endpoint

| Item | Value |
|---|---|
| Endpoint URL | `ws://localhost:8080/stompWebsocket` |
| SockJS URL | `http://localhost:8080/stompWebsocket` |
| Allowed origin | `http://127.0.0.1:5500` |
| Send destination | `/app/send` |
| Subscribe topic | `/topic/messages` |

### Message Flow

1. Client connects to `http://localhost:8080/stompWebsocket` via SockJS.
2. Client subscribes to `/topic/messages` to receive broadcasts.
3. Client sends a plain-text message to `/app/send`.
4. Server echoes the message to all subscribers on `/topic/messages`.

## HTML Client

A ready-to-use browser client is included at `src/main/htmlClient/ClienteStomp.html`.

To use it, open the file with a local server on port 5500 (e.g. VS Code Live Server), then:
1. Click **Conectar** to establish the WebSocket connection.
2. Type a message and click **Enviar**.
3. Received messages appear in the message list.

## Configuration

`src/main/resources/application.yml`:

```yaml
server:
  port: ${SERVER_PORT:8080}   # override with env var

spring:
  application:
    name: STOMP-WebSocket
  profiles:
    active: dev
```

## Running Tests

```bash
./mvnw test
```

### Test Coverage

| Test Class | Type | What it verifies |
|---|---|---|
| `StompWebsocketApplicationTests` | Integration | Spring context loads; required beans are present |
| `ChatControllerTest` | Unit | Echo logic, empty strings, special characters, long messages |
| `WebSocketConfigTest` | Unit (Mockito) | Broker destination, app prefix, endpoint path, allowed origin, SockJS |
| `WebSocketIntegrationTest` | Integration | SockJS `/info` endpoint is reachable and reports WebSocket support |

## Project Structure

```
src/
├── main/
│   ├── java/com/project/stomp_websocket/
│   │   ├── StompWebsocketApplication.java   # Entry point
│   │   ├── config/
│   │   │   └── WebSocketConfig.java         # STOMP + SockJS configuration
│   │   └── controller/
│   │       └── ChatController.java          # Message handler
│   ├── resources/
│   │   ├── application.yml
│   │   └── banner.txt
│   └── htmlClient/
│       └── ClienteStomp.html               # Browser test client
└── test/
    └── java/com/project/stomp_websocket/
        ├── StompWebsocketApplicationTests.java
        ├── WebSocketIntegrationTest.java
        ├── config/
        │   └── WebSocketConfigTest.java
        └── controller/
            └── ChatControllerTest.java
```
