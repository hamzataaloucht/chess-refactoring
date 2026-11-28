# Code smells: model and AI

Classes: Board, Move, Figure, King, Queen, Rook, Bishop, Knight, Pawn, Square, Player, AIMove.
Line numbers refer to the original code (tag `original`).

| ID | Smell | Where | Principle | Planned fix |
|----|-------|-------|-----------|-------------|
| M1 | Global singleton board, fetched everywhere with `Board.getBoard()` | Board 20-24; used in every piece, Move, Square, Figure, AIMove | DIP, hard to test | Dependency injection |
| M2 | Game logic calls the window: sounds, `winner()`, `updateBoard()`, `rotateBoard()`, enabling the board panel | Board.performMove 236-283, Board.switchTurn 353-355, AIMove 72, 95, 100 | SRP, DIP | Observer |
| M3 | Game logic opens a Swing dialog | Board 230 (`new PromotionDialog`) | SRP, DIP | PromotionHandler interface implemented by the UI |
| M4 | Model reads static UI settings | Board 238 and 353, Figure 184 (`SettingsFrame.isSoundEffects()`, `getTheme()`) | DIP, global state | Injected Settings object |
| M5 | Integer constants for move types and move filters | Move 9-24 | Primitive obsession, OCP | Enums |
| M6 | Type checks with `instanceof King` / `instanceof Pawn` | Move 76, 85; Board 427, 442; AIMove 157, 164, 285 | OCP, LSP | Polymorphism |
| M7 | Strings compared with `!=` | Figure 143 (`getCode() != "P"`) | Bug-prone | Polymorphism / equals |
| M8 | A model class loads images; static `themeChanged` flag | Figure 181-200, Figure 23 | SRP | Icon loading moved to the UI |
| M9 | Long method mixing castling, king search, check, checkmate and stalemate; king search loop written twice | Board.isMoveValid 390-488 (duplicate at 425-447) | SRP, DRY | Extract methods (findKing) |
| M10 | A move is played and undone by hand to test it, repeating the logic of performMove | Board.isMoveValid 415-417 and 485-487, Board.performMove 206-216 | DRY | Command (execute / undo) |
| M11 | Pieces are created in three different places | Square.setUpPieces 99-138, Board 227, PromotionDialog 18-21 | DRY, OCP | Factory |
| M12 | Rook, Bishop and Queen repeat the same move-generation code, only the directions differ | Rook, Bishop, Queen getAllPossibilities | DRY | Template Method |
| M13 | A model class handles mouse clicks | Square.onClick 44-83 | SRP | Controller (MVC) |
| M14 | The game phase is a public mutable flag checked in many places, even in move generation | Board 52 (`endOfGame`), Figure 84 | Encapsulation | State |
| M15 | AI difficulty is a non-final static int (typo `AGGESSIVE`) and weights live in 8 parallel arrays indexed by it | AIMove 15-38 | OCP | Difficulty enum + Strategy |
| M16 | Hand-written insertion sort that re-scores moves at every comparison | AIMove.insertionSort 113-125 | Reinventing the library | List.sort with a Comparator |
| M17 | Exception swallowed with a print | Board 259 | Robustness | Remove with M2 |
| M18 | Dead code: empty `addToTurn`, unused Swing imports | Board 70, Board 12-14 | Clarity | Delete |
