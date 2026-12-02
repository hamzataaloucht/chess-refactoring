package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Check: giving check, and moves that would leave the own king in check. */
class CheckTest extends BoardTestBase {

    @BeforeEach
    void startFromEmptyBoard() {
        clearBoard();
    }

    @Test
    void moveThatAttacksTheKingIsMarkedAsCheck() {
        place(new King(false), 5, 8);
        place(new King(true), 5, 1);
        Figure rook = place(new Rook(true), 1, 1);

        Move rookToA8 = moveTo(rook, 1, 8);
        assertTrue(rookToA8.isCheck());
        assertFalse(rookToA8.isCheckmate());
    }

    @Test
    void pinnedPieceCannotMove() {
        place(new King(true), 5, 1);
        Figure bishop = place(new Bishop(true), 5, 2);
        place(new Rook(false), 5, 8);
        place(new King(false), 1, 8);

        assertEquals(0, legalMoveCount(bishop));
    }

    @Test
    void kingCannotMoveOntoAnAttackedSquare() {
        Figure king = place(new King(true), 5, 1);
        place(new Rook(false), 4, 8);
        place(new King(false), 8, 8);

        assertEquals(3, legalMoveCount(king));
        assertEquals(null, moveTo(king, 4, 1));
        assertEquals(null, moveTo(king, 4, 2));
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
