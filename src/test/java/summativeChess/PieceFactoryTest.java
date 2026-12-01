package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PieceFactoryTest {

    @Test
    void createsTheRequestedPieceAndColour() {
        Figure piece = PieceFactory.create(PieceType.KNIGHT, false);

        assertTrue(piece instanceof Knight);
        assertFalse(piece.isWhiteFigure());
    }

    @Test
    void backRowsFollowTheChessOrder() {
        Class<?>[] order = { Rook.class, Knight.class, Bishop.class, Queen.class,
                King.class, Bishop.class, Knight.class, Rook.class };

        for (int h = 1; h <= 8; h++) {
            Figure white = PieceFactory.startingPiece(h, 1);
            Figure black = PieceFactory.startingPiece(h, 8);

            assertEquals(order[h - 1], white.getClass(), "row 1, column " + h);
            assertEquals(order[h - 1], black.getClass(), "row 8, column " + h);
            assertTrue(white.isWhiteFigure());
            assertFalse(black.isWhiteFigure());
        }
    }

    @Test
    void pawnsOnRowsTwoAndSevenAndNothingInTheMiddle() {
        for (int h = 1; h <= 8; h++) {
            assertTrue(PieceFactory.startingPiece(h, 2) instanceof Pawn);
            assertTrue(PieceFactory.startingPiece(h, 7) instanceof Pawn);
            for (int v = 3; v <= 6; v++) {
                assertNull(PieceFactory.startingPiece(h, v), "column " + h + ", row " + v);
            }
        }
    }
}
