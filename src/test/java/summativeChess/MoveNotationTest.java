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
        // The original code lost the move type when a line ended with "+" or "#"
        assertEquals(MoveType.MOVE, readBack.getTypeOfTurn());
    }

    @Test
    void captureThatGivesCheckIsReadBackAsACapture() {
        clearBoard();
        place(new King(false), 5, 8);
        place(new King(true), 1, 1);
        Figure rook = place(new Rook(true), 5, 2);
        Figure pawn = place(new Pawn(false), 5, 6);

        Move readBack = new Move(" 1: R e2-e6+", board);

        assertTrue(readBack.isCheck());
        assertSame(rook, readBack.getFigure());
        assertSame(pawn, readBack.getEatenFigure());
        assertEquals(MoveType.ATTACK, readBack.getTypeOfTurn());
    }

    @Test
    void checkmateIsSavedWithAHashAndReadBack() {
        clearBoard();
        place(new King(true), 7, 1);
        Figure rook = place(new Rook(true), 1, 1);
        place(new King(false), 7, 8);
        place(new Pawn(false), 6, 7);
        place(new Pawn(false), 7, 7);
        place(new Pawn(false), 8, 7);

        String saved = moveTo(rook, 1, 8).toString();
        assertEquals(" 1: R a1-a8#", saved);

        Move readBack = new Move(saved, board);
        assertTrue(readBack.isCheckmate());
        assertEquals(MoveType.MOVE, readBack.getTypeOfTurn());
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
