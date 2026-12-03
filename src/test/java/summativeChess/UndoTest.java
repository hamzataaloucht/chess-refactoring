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

    private Move moveTo(Figure figure, int h, int v) {
        for (Move move : figure.getAllMoves(MoveFilter.VALID_MOVES, board)) {
            if (move.getDestination() == board.getSquare(h, v)) {
                return move;
            }
        }
        return null;
    }
}
