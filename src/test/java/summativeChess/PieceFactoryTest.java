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
    void startingPositionMatchesTheRealBoard() {
        // The factory must place exactly the same pieces as the original setup code
        Square square = new Square(1, 1);
        for (int h = 1; h <= 8; h++) {
            for (int v = 1; v <= 8; v++) {
                square.setHPos(h);
                square.setVPos(v);
                square.setFigure(null);
                square.setUpPieces();
                Figure expected = square.getFigure();
                Figure actual = PieceFactory.startingPiece(h, v);

                if (expected == null) {
                    assertNull(actual, "square " + h + "," + v);
                } else {
                    assertEquals(expected.getClass(), actual.getClass(), "square " + h + "," + v);
                    assertEquals(expected.isWhiteFigure(), actual.isWhiteFigure(), "colour on " + h + "," + v);
                }
            }
        }
    }
}
