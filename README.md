# aChatServer

`aChatServer` is a Java WebSocket chat server with an HTTP endpoint for
checking whether a username is available. It keeps an in-memory list of
connected users and the 500 most recent chat messages.

## Features

- WebSocket chat on port `8080`
- HTTP username availability checks on port `8081`
- Alphanumeric usernames from 1 to 15 characters
- In-memory connected-user and message lists
- Join and disconnect notifications
- Maven build and executable JAR output

## Requirements

- Java 26
- Maven

## Run the server

From the repository root:

```bash
mvn clean package
java -jar target/aChatServer2-1.0-SNAPSHOT-jar-with-dependencies.jar
```

You can also run it directly through Maven:

```bash
mvn compile exec:java
```

By default, the server listens on `localhost:8080` for WebSocket connections
and `localhost:8081` for HTTP username checks.

## Configuration

Override the bind address and ports with JVM system properties:

```bash
java \
  -Dserver.host=0.0.0.0 \
  -Dserver.chatPort=8080 \
  -Dserver.usernamePort=8081 \
  -jar target/aChatServer2-1.0-SNAPSHOT-jar-with-dependencies.jar
```

| Property | Default | Description |
| --- | --- | --- |
| `server.host` | `localhost` | Address on which both servers listen |
| `server.chatPort` | `8080` | WebSocket chat server port |
| `server.usernamePort` | `8081` | HTTP username server port |

## Username availability

Send an HTTP `GET` request to:

```text
http://localhost:8081/check-username?username=ExampleUser
```

The response is:

- `AVAILABLE` when the name is valid and is not in use
- `TAKEN` when the name is invalid or already in use

Usernames must match `[a-zA-Z0-9]{1,15}`.

## WebSocket protocol

Connect to:

```text
ws://localhost:8080
```

Messages are exchanged as JSON objects. The server recognizes these message
types:

| Type | Purpose |
| --- | --- |
| `connection` | Registers a username and returns the current user and message lists |
| `message` | Sends chat text and adds it to the in-memory message history |
| `request` | Requests server data, such as `messageList` |

A connection message should include a username and a `messageType`:

```json
{
  "messageType": "connection",
  "message": "",
  "user": {
    "username": "ExampleUser"
  }
}
```

A chat message uses the same structure with `messageType` set to `message`:

```json
{
  "messageType": "message",
  "message": "Hello!",
  "user": {
    "username": "ExampleUser"
  }
}
```

To request the latest 500 messages:

```json
{
  "messageType": "request",
  "message": "messageList",
  "user": {
    "username": "ExampleUser"
  }
}
```

## Build

Build the project and produce both standard and dependency-inclusive JAR
files:

```bash
mvn clean package
```

The GitHub Actions workflow also runs `mvn clean verify` for pushes and pull
requests targeting `main`.
