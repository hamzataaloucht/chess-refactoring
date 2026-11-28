# Chess

![CI](https://github.com/hamzataaloucht/chess-refactoring/actions/workflows/ci.yml/badge.svg)

A desktop chess game in Java: play against a friend or the computer, with
move highlighting, a timer, themes and saved games you can replay.

The game was originally written by Dennis Krasnov
(https://github.com/Dennis-Krasnov/Chess). We are giving its code a
cleaner design, one small step at a time, while keeping the game exactly
as it plays today. Every step is checked by tests.

Made by Hamza Taaloucht and Yahya Talib.

## Working on it together

- Each change lives on its own branch and comes in through a pull request.
- One of us writes it, the other reviews and merges it.
- Commits are small, and each one builds and passes the tests.
- After big changes we play through docs/manual-checklist.md.

## Run it

You need Java 17 and Maven.

    mvn package
    java -jar target/chess-refactoring-1.0.jar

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

