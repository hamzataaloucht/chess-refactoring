package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Saved games store each move as a line of text (Move.toString), and the replay reads it back
 * (the Move(String, Board) constructor). These tests protect that format.
 */
class MoveNotationTest extends BoardTestBase {

    @Test
    void whiteMoveIsSavedWithTurnPieceAndSquares() {
        assertEquals(" 1: P e2-e4", moveTo(pieceAt(5, 2), 5, 4).toString());
    }

    @Test
    void blackMoveIsSavedWithoutTheTurnNumber() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));

        assertEquals("    P e7-e5", moveTo(pieceAt(5, 7), 5, 5).toString());
    }

    @Test
    void savedMoveIsReadBackOnTheSamePosition() {
        Move move = new Move(" 1: P e2-e4", board);

        assertSame(board.getSquare(5, 2), move.getStart());
        assertSame(board.getSquare(5, 4), move.getDestination());
        assertSame(pieceAt(5, 2), move.getFigure());
        assertEquals(MoveType.MOVE, move.getTypeOfTurn());
    }

    @Test
    void savedCaptureIsReadBackWithTheEatenPiece() {
        clearBoard();
        Figure rook = place(new Rook(true), 4, 4);
        Figure pawn = place(new Pawn(false), 4, 6);

        Move move = new Move(" 3: R d4-d6", board);

        assertSame(rook, move.getFigure());
        assertSame(pawn, move.getEatenFigure());
        assertEquals(MoveType.ATTACK, move.getTypeOfTurn());
    }

    @Test
    void castlingIsSavedAsZeroZeroAndReadBack() {
        clearBoard();
        Figure king = place(new King(true), 5, 1);
        place(new Rook(true), 8, 1);
        place(new King(false), 5, 8);

        assertEquals(" 1: 0-0", moveTo(king, 7, 1).toString());

        Move readBack = new Move(" 1: 0-0", board);
        assertEquals(MoveType.CASTLE_RIGHT, readBack.getTypeOfTurn());
        assertSame(board.getSquare(5, 1), readBack.getStart());
        assertSame(board.getSquare(7, 1), readBack.getDestination());
    }

    @Test
    void checkIsSavedWithAPlusAndReadBack() {
        clearBoard();
        place(new King(false), 5, 8);
        place(new King(true), 5, 1);
        Figure rook = place(new Rook(true), 1, 1);

        String saved = moveTo(rook, 1, 8).toString();
        assertEquals(" 1: R a1-a8+", saved);

        Move readBack = new Move(saved, board);
        assertTrue(readBack.isCheck());
        assertSame(board.getSquare(1, 8), readBack.getDestination());
        // Known bug in the original code, kept as it is: when a line ends with "+" or "#",
        // the move type is not read back (it should be MOVE).
        assertEquals(MoveType.ALLIED_ATTACK, readBack.getTypeOfTurn());
    }

    private Move moveTo(Figure figure, int h, int v) {
        for (Move move : figure.getAllMoves(MoveFilter.VALID_MOVES, board)) {
            if (move.getDestination() == board.getSquare(h, v)) {
                return move;
            }
        }
        return null;
    }
}
