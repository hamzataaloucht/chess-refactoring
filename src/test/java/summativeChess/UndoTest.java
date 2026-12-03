package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Taking back moves with Board.undoLastMove (Command pattern). */
class UndoTest extends BoardTestBase {

    @Test
    void undoPutsThePieceBack() {
        Figure pawn = pieceAt(5, 2);
        Move move = moveTo(pawn, 5, 4);
        board.performMove(move);

        assertSame(move, board.undoLastMove());

        assertSame(pawn, pieceAt(5, 2));
        assertNull(pieceAt(5, 4));
    }

    @Test
    void undoGivesTheTurnBack() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        board.performMove(moveTo(pieceAt(5, 7), 5, 5));
        assertEquals(2, board.getTurn());

        board.undoLastMove();

        assertFalse(board.isWhiteMove());
        assertEquals(1, board.getTurn());
        assertEquals(1, board.getMoveHistory().size());
    }

    @Test
    void movesCanBeUndoneUntilTheStart() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        board.performMove(moveTo(pieceAt(5, 7), 5, 5));

        board.undoLastMove();
        board.undoLastMove();

        assertTrue(board.isWhiteMove());
        assertEquals(1, board.getTurn());
        assertTrue(board.getMoveHistory().isEmpty());
        assertFalse(board.canUndo());
        assertNull(board.undoLastMove());
    }

    @Test
    void theSameMoveCanBePlayedAgainAfterUndo() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        board.undoLastMove();

        Move again = moveTo(pieceAt(5, 2), 5, 4);

        assertTrue(again != null);
        assertEquals(" 1: P e2-e4", again.toString());
    }

    @Test
    void undoBringsBackATakenPiece() {
        clearBoard();
        place(new King(true), 5, 1);
        place(new King(false), 5, 8);
        Figure rook = place(new Rook(true), 1, 1);
        Figure pawn = place(new Pawn(false), 1, 6);
        board.performMove(moveTo(rook, 1, 6));

        board.undoLastMove();

        assertSame(rook, pieceAt(1, 1));
        assertSame(pawn, pieceAt(1, 6));
    }

    @Test
    void undoingACastlePutsKingAndRookBackAndCastlingIsAllowedAgain() {
        clearBoard();
        Figure king = place(new King(true), 5, 1);
        Figure rook = place(new Rook(true), 8, 1);
        place(new King(false), 5, 8);
        board.performMove(moveTo(king, 7, 1));
        assertSame(rook, pieceAt(6, 1));

        board.undoLastMove();

        assertSame(king, pieceAt(5, 1));
        assertSame(rook, pieceAt(8, 1));
        assertNull(pieceAt(6, 1));
        assertNull(pieceAt(7, 1));
        assertTrue(moveTo(king, 7, 1) != null);
    }

    @Test
    void undoingAPromotionGivesThePawnBack() {
        clearBoard();
        place(new King(true), 5, 1);
        place(new King(false), 8, 8);
        Figure pawn = place(new Pawn(true), 1, 7);
        board.performMove(moveTo(pawn, 1, 8));
        assertTrue(pieceAt(1, 8) instanceof Queen);

        board.undoLastMove();

        assertSame(pawn, pieceAt(1, 7));
        assertNull(pieceAt(1, 8));
    }

    @Test
    void undoingCheckmateLetsTheGameContinue() {
        clearBoard();
        place(new King(true), 7, 1);
        Figure rook = place(new Rook(true), 1, 1);
        place(new King(false), 7, 8);
        place(new Pawn(false), 6, 7);
        place(new Pawn(false), 7, 7);
        place(new Pawn(false), 8, 7);
        board.performMove(moveTo(rook, 1, 8));
        assertTrue(board.isEndOfGame());

        board.undoLastMove();

        assertFalse(board.isEndOfGame());
        assertTrue(board.isWhiteMove());
        assertSame(rook, pieceAt(1, 1));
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
