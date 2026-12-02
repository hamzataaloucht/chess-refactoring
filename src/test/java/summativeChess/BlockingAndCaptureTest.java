package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Pieces in the way: blocking, capturing, and the special pawn rules. */
class BlockingAndCaptureTest extends BoardTestBase {

    @BeforeEach
    void startFromEmptyBoard() {
        clearBoard();
    }

    @Test
    void rookStopsBeforeItsOwnPiece() {
        Figure rook = place(new Rook(true), 4, 4);
        place(new Pawn(true), 4, 6);

        assertEquals(11, legalMoveCount(rook));
        assertTrue(hasMoveTo(rook, 4, 5));
        assertFalse(hasMoveTo(rook, 4, 6));
    }

    @Test
    void rookCapturesAnEnemyButCannotJumpOverIt() {
        Figure rook = place(new Rook(true), 4, 4);
        place(new Pawn(false), 4, 6);

        assertEquals(12, legalMoveCount(rook));
        assertTrue(hasMoveTo(rook, 4, 6));
        assertFalse(hasMoveTo(rook, 4, 7));
    }

    @Test
    void pawnCapturesDiagonallyButNotForward() {
        Figure pawn = place(new Pawn(true), 5, 4);
        place(new Pawn(false), 5, 5);
        place(new Pawn(false), 4, 5);

        assertEquals(1, legalMoveCount(pawn));
        assertTrue(hasMoveTo(pawn, 4, 5));
    }

    @Test
    void pawnMovesTwoSquaresOnlyFromItsStartingRow() {
        Figure onStartRow = place(new Pawn(true), 1, 2);
        Figure alreadyMoved = place(new Pawn(true), 8, 3);

        assertEquals(2, legalMoveCount(onStartRow));
        assertEquals(1, legalMoveCount(alreadyMoved));
    }

    private boolean hasMoveTo(Figure figure, int h, int v) {
        for (Move move : figure.getAllMoves(MoveFilter.VALID_MOVES, board)) {
            if (move.getDestination() == board.getSquare(h, v)) {
                return true;
            }
        }
        return false;
    }
}
