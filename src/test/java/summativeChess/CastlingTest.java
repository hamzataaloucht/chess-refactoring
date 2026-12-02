package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Castling: when it is allowed, when it is not, and where the pieces end up. */
class CastlingTest extends BoardTestBase {

    private Figure king;

    @BeforeEach
    void kingAndRooksOnly() {
        clearBoard();
        king = place(new King(true), 5, 1);
        place(new Rook(true), 1, 1);
        place(new Rook(true), 8, 1);
        place(new King(false), 5, 8);
    }

    @Test
    void kingSideCastlingIsAllowed() {
        Move castle = moveTo(king, 7, 1);
        assertNotNull(castle);
        assertEquals(MoveType.CASTLE_RIGHT, castle.getTypeOfTurn());
    }

    @Test
    void queenSideCastlingIsAllowed() {
        Move castle = moveTo(king, 3, 1);
        assertNotNull(castle);
        assertEquals(MoveType.CASTLE_LEFT, castle.getTypeOfTurn());
    }

    @Test
    void noCastlingThroughAnAttackedSquare() {
        place(new Rook(false), 6, 8);
        king.resetValidMoves();

        assertNull(moveTo(king, 7, 1));
    }

    @Test
    void noCastlingAfterTheKingHasMoved() {
        king.setHasMoven(true);

        assertNull(moveTo(king, 7, 1));
        assertNull(moveTo(king, 3, 1));
    }

    @Test
    void castlingMovesBothKingAndRook() {
        board.performMove(moveTo(king, 7, 1));

        assertEquals(king, pieceAt(7, 1));
        assertNotNull(pieceAt(6, 1));
        assertEquals(Rook.class, pieceAt(6, 1).getClass());
        assertNull(pieceAt(8, 1));
        assertNull(pieceAt(5, 1));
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
