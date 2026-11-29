# CK metrics

Measured with the CK tool (github.com/mauricioaniche/ck) on `src/main/java`.
Raw data: `before.csv` (original code, 29 Nov 2026). The same tool will be used for `after.csv`.

- WMC: sum of the complexity of a class's methods. High = the class does too much.
- CBO: number of other classes a class depends on. High = hard to change alone.
- LCOM: pairs of methods that share no field. High = the class mixes unrelated jobs.
- LOC: lines of code, without blank lines and comments.

## Original code: main classes

| Class | WMC | CBO | LCOM | LOC |
|-------|-----|-----|------|-----|
| ChessFrame | 113 | 11 | 125 | 765 |
| Board | 110 | 11 | 265 | 300 |
| AIMove | 69 | 9 | 13 | 199 |
| Move | 66 | 5 | 122 | 232 |
| Square | 61 | 10 | 16 | 118 |
| Figure | 34 | 5 | 83 | 115 |
| SquareButton | 28 | 6 | 0 | 81 |
| SettingsFrame | 27 | 3 | 0 | 162 |
| PromotionDialog | 7 | 8 | 0 | 64 |

Whole project: 19 classes, 2357 lines of code.

## What the numbers show

- WMC: ChessFrame (113) and Board (110) are by far the most complex classes. ChessFrame does everything for the window (U1, U2) and Board mixes rules, game flow and UI calls (M2, M9).
- CBO: ChessFrame and Board (11 each) and Square (10) depend on the most classes. Board calls the window and the settings (M2, M4). Square creates every kind of piece and handles clicks (M11, M13).
- LCOM: Board (265), ChessFrame (125) and Move (122) have the least cohesion: their methods work on unrelated fields, a sign that each class has several jobs.

## What we expect after the refactoring

- Lower WMC and LCOM for ChessFrame and Board, because their jobs move to new classes (SoundPlayer, controller, Command, State).
- Lower CBO for Board and Square, because they stop depending on the UI and on concrete piece classes (Observer, Factory, controller).
- More classes overall, each one smaller and simpler.

Note: LCOM is also high for classes made mostly of getters and setters (Move, Player), because each getter uses a different field. We compare these classes with care.