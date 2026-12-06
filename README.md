# Chess

![CI](https://github.com/hamzataaloucht/chess-refactoring/actions/workflows/ci.yml/badge.svg)

A desktop chess game in Java: play against a friend or the computer, with
move highlighting, a timer, themes, undo, and saved games you can replay.

The game was originally written by Dennis Krasnov
(https://github.com/Dennis-Krasnov/Chess). We refactored it for a software
engineering course: same game, cleaner design, every step checked by tests.

Made by Hamza Taaloucht and Yahya Talib.

The report: [report.pdf](report.pdf) (LaTeX source in `docs/report`).

## Setup

You need git, Java 17 and Maven 3.

    git clone https://github.com/hamzataaloucht/chess-refactoring.git
    cd chess-refactoring
    mvn package
    java -jar target/chess-refactoring-1.0.jar

`mvn package` compiles the game, runs all tests and builds the jar.
Run only the tests with `mvn test`.

### With Docker

    docker build -t chess-refactoring .

This builds the game and runs all tests in a clean container, like the CI
does. The game itself has a window, so to play it from Docker the container
needs your screen. On Linux:

    xhost +local:docker
    docker run --rm -e DISPLAY=$DISPLAY -v /tmp/.X11-unix:/tmp/.X11-unix chess-refactoring

On macOS and Windows, running the jar with Java is simpler.

## Usage

- **New game:** File > New. Type the players' names, tick White CPU or
  Black CPU to let the computer play that side, choose its difficulty
  (Passive, Aggressive, Easy or Medium) and an optional timer, then press Start.
- **Move a piece:** click one of your pieces, then click a highlighted square.
  Click the piece again to cancel. A pawn that reaches the last row opens a
  window to choose its new piece.
- **Undo:** Edit > Undo, or Ctrl+Z (Cmd+Z on a Mac). Against the CPU it takes
  back your move and the CPU's answer.
- **Settings:** Options > Settings to turn move highlighting, sounds and board
  rotation on or off, and to change the theme of the pieces.
- **Save and replay:** File > Save writes the game to a `.chess` file;
  File > Open replays a saved game move by move.

## What we changed

Each change fixes a problem we found in the original code (see the report).

| Pattern | Where | What it fixed |
|---------|-------|---------------|
| Observer | `GameListener`, `Board`, `SoundPlayer` | The rules called the window to play sounds and show the winner |
| Simple Factory | `PieceFactory`, `PieceType` | Pieces were created in three places |
| Dependency injection | `ChessFrame.main` | `Board` and `ChessFrame` were global singletons |
| Model-View-Controller | `GameController` | `Square` handled mouse clicks |
| Template Method | `SlidingPiece` | Rook, Bishop and Queen repeated the same code |
| Strategy | `MoveEvaluator`, `WeightedMoveEvaluator`, `Difficulty` | AI levels were an int and nine parallel arrays |
| Command | `GameCommand`, `MoveCommand` | Moves could not be undone; new Edit > Undo |
| State | `GameState` and its three states | The game phase was checked with flags everywhere |

Smaller changes: enums for move types, a `Settings` object instead of static
settings, `PieceIcons` so the pieces no longer load their own images, and the
window split into `NewGamePanel` and `SoundPlayer`.

## Results

- From no tests to 80 JUnit tests; line coverage of the model from 66% to 86%.
- 19 classes before, 41 after; the average class is half the size and half as complex (CK metrics in `docs/metrics`).

## Folders

- `src/main/java`: the game
- `src/test/java`: the tests
- `docs/report`: the report (LaTeX)
- `docs/uml`: class diagrams, before and after
- `docs/metrics`: CK metrics before and after
- `docs/smells-model.md`, `docs/smells-ui.md`: the problems we found

## How we worked

- Each change lives on its own branch and comes in through a pull request.
- One of us writes it, the other reviews and merges it.
- Commits are small, and each one builds and passes the tests.

---

# Original README

# Chess
The game chess I wrote for a school project when I was in grade 10. Features parallelism, game theory, serializing game state, and more.

### How to run

 ```bash
wget https://github.com/Dennis-Krasnov/Chess/blob/master/DennisKrasnovChess.jar
java -jar DennisKrasnovChess.jar
 ```

### Screenshots

#### Totally useless loading screen :)

![Totally useless loading screen](images/loading_screen.png)

#### Highlighting available moves

![Highlighting available moves](images/gameplay.png)

#### Game AI

![Game AI](images/new_game.png)

#### Customization

![Customization](images/customizability.png)

#### Advanced moves

![Advanced moves](images/castling.png)

