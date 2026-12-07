# aChatServer


![GitHub Release](https://img.shields.io/github/v/release/ALF188/aChatServer)
![License](https://img.shields.io/badge/License-MIT-green.svg)


aChatServer is a Java WebSocket chat server with an HTTP endpoint for
checking whether a username is available. It keeps an in-memory list of
connected users and the 500 most recent chat messages.

## Features

- WebSocket chat on port `8080`
- HTTP username availability checks on port `8081`
- Allows alphanumeric usernames from 1 to 15 characters
- Connected user and message lists
- Join and disconnect notifications

## Requirements

- Java 26
- Maven (for building)

## Run the server

Download the latest jar from the [Releases](https://github.com/ALF188/aChatServer/releases/latest) page.

Run the jar file:

```bash
java -jar aChatServer.jar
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
  -jar target/aChatServer.jar
```

| Property | Default | Description |
| --- | --- | --- |
| `server.host` | `localhost` | Address on which both servers listen |
| `server.chatPort` | `8080` | WebSocket chat server port |
| `server.usernamePort` | `8081` | HTTP username server port |

## Username availability

Send an HTTP `GET` request to:

```text
http://localhost:8081/check-username?username=user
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
  "user": {
    "id": "temp"
    "properties": {
      "username": "user"
    }
  },
  "message": ""
}
```

A chat message uses the same structure with `messageType` set to `message`:

```json
{
  "messageType": "message",
  "user": {
    "id": "95117ad6-4ba4-4284-8616-01eecc21869e"
    "properties": {
      "username": "user"
    }
  }
  "message": "Hello!"
}
```

To request the latest 500 messages:

```json
{
  "messageType": "request",
  "user": {
    "id": "95117ad6-4ba4-4284-8616-01eecc21869e"
    "properties": {
      "username": "user"
    }
  },
  "message": "messageList"
}
```

## Build

Build the project to a jar: 

```bash
mvn clean package
```

## Known Limitations

Currently, the client only allows text to be sent to / from the server.

## AI Assistance

AI was used as a reference to help understand the libraries used.
No code was generated using AI.