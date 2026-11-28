# Manual test checklist

Our unit tests only check the chess rules. This list covers what they cannot:
the window, menus, sounds, AI and saved games. We go through it after every
big refactoring and before the final version.

How to run the game:

    mvn package
    java -jar target/chess-refactoring-1.0.jar

Play human vs human unless said otherwise (File > New, untick White CPU and Black CPU, Start).

## Game

1. The game starts and shows the board in the starting position.
2. Clicking a piece highlights its legal moves; clicking it again deselects it.
3. A piece can only move to a legal square, and only on its own turn.
4. Captures remove the captured piece; every move appears in the history.
5. Castling works on both sides (king side: 1. e4 e5 2. Nf3 Nc6 3. Bc4 Bc5, then king e1 to g1).
6. Check is announced and only moves that stop the check are allowed.
7. Checkmate ends the game and shows the winner (fool's mate: 1. f3 e5 2. g4 Qh4).
8. A pawn reaching the last row opens the promotion dialog.

## AI and timer

9. Against the CPU (Black CPU ticked), the CPU answers every move, at every difficulty.
10. CPU vs CPU plays a full game without freezing.
11. With a timer, only the clock of the player to move runs; at 0:00 the other player wins.

## Menus and settings

12. File > New: names longer than 10 characters or empty names are refused.
13. Options > Settings: highlight on/off, sound on/off, rotate board and themes all work; Reset to default restores them.
14. File > Save to a .chess file, then File > Open replays the same game.
15. Help > Rules and Help > About open their windows.
16. Sounds play for move, capture, castle, check and checkmate.

## Known issues in the original game (not caused by us)

- En passant is not implemented.