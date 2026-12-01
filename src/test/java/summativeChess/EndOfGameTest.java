package summativeChess;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Checkmate, stalemate and promotion are flags on the move that causes them. */
class EndOfGameTest extends BoardTestBase {

    @BeforeEach
    void startFromEmptyBoard() {
        clearBoard();
    }

    @Test
    void backRankMateIsCheckmate() {
        place(new King(false), 8, 8);
        place(new Pawn(false), 7, 7);
        place(new Pawn(false), 8, 7);
        place(new King(true), 5, 1);
        Figure rook = place(new Rook(true), 1, 1);

        Move mate = moveTo(rook, 1, 8);
        assertNotNull(mate);
        assertTrue(mate.isCheckmate());
        assertFalse(mate.isCheck());   // the original code clears "check" when it sets "checkmate"
    }

    @Test
    void noLegalMoveWithoutCheckIsStalemate() {
        place(new King(false), 8, 8);
        place(new King(true), 7, 6);
        Figure queen = place(new Queen(true), 6, 5);

        Move stalemate = moveTo(queen, 6, 7);
        assertNotNull(stalemate);
        assertTrue(stalemate.isStalemate());
        assertFalse(stalemate.isCheckmate());
    }

    @Test
    void pawnReachingTheLastRowIsPromotion() {
        Figure pawn = place(new Pawn(true), 1, 7);

        Move toLastRow = moveTo(pawn, 1, 8);
        assertNotNull(toLastRow);
        assertTrue(toLastRow.isPromotion());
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
