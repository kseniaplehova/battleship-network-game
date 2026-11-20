# Battleship Network Game

A two-player client–server Battleship game in Java: a socket server pairs players into game sessions, and clients talk to it over a simple text protocol. The client has a JavaFX interface and a console interface.

**University project — BSU, Faculty of Mechanics and Mathematics** (assignment: network game "Battleship").

## Features

- Socket server (`ServerSocket`, port `5555`) with one thread per connected client.
- `GameManager` queues waiting players and starts a `GameSession` for each pair; the session handles ship placement, turns, shots and the end of the game (including opponent disconnect).
- Own line-based message protocol: `TYPE` or `TYPE:payload`, encoded and decoded by `ProtocolCodec`. Message types: `HELLO`, `ERROR`, `DISCONNECT`, `WAITING`, `GAME_START`, `PLACE_SHIP`, `SHIPS_READY`, `SHOT`, `SHOT_RESULT`, `ENEMY_SHOT`, `TURN`, `GAME_END`.
- Game model: 10x10 `Board`, ships of 4, 3, 2 and 1 decks (`ShipType`), cell and shot-result states, placement rules (ships may not touch).
- Client: `ClientConnection` (socket and reader thread), `ClientController` (reacts to server messages), JavaFX UI (`BattleshipApp`, `GameView`, `GridView`) and a `ConsoleUI` class (`ConsoleUI.start(host, port)`; it has no `main`, so it must be called from your own launcher).
- Logging with Log4j2 and `java.util.logging`.

## Project structure

```
src/main/java/com/example/battleship/
  model/            Board, Ship, ShipType, CellState, ShotResult, GameState
  server/           BattleshipServer, GameManager, GameSession, ClientHandler
  server/protocol/  Message, MessageType, ProtocolCodec
  client/           BattleshipClient, ClientConnection, ClientController
  client/ui/        ConsoleUI;  client/ui/fx/  JavaFX views
  config/ util/
src/test/java/      TestNG tests mirroring the main packages
lib/                third-party jars (Log4j2, TestNG, JUnit, Mockito, ...)
javafx-sdk-26.0.1/  JavaFX SDK
```

## Tech stack

Java (the IntelliJ project uses JDK 24), JavaFX 26, Java sockets and threads, Log4j2, TestNG.

## How to run

The project is a plain IntelliJ IDEA module (no Maven or Gradle).

1. Open the folder in IntelliJ IDEA. The jars in `lib/` and the JavaFX SDK in `javafx-sdk-26.0.1/lib` are already referenced as libraries in `.idea/`.
2. Run `com.example.battleship.server.BattleshipServer` to start the server on port 5555.
3. Run `com.example.battleship.client.ui.fx.BattleshipApp` twice (two clients; it connects to `localhost:5555`). When running the JavaFX client, add VM options such as `--module-path javafx-sdk-26.0.1/lib --add-modules javafx.controls`.

## Tests

25 test classes with about 200 test methods cover the model, the protocol codec and messages, the server classes, and the client logic and UI classes. They use TestNG; `src/test/resources/testng.xml` lists the suite. Run them from IntelliJ.

## Author

Ksenia Plehova — [GitHub](https://github.com/kseniaplehova)
