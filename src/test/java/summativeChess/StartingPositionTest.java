package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StartingPositionTest extends BoardTestBase {

    @Test
    void whiteHasTwentyLegalMoves() {
        assertEquals(20, totalLegalMoves(true));
    }

    @Test
    void blackHasTwentyLegalMoves() {
        assertEquals(20, totalLegalMoves(false));
    }

    @Test
    void eachPawnHasTwoMoves() {
        for (int h = 1; h <= 8; h++) {
            assertEquals(2, legalMoveCount(pieceAt(h, 2)), "white pawn on column " + h);
            assertEquals(2, legalMoveCount(pieceAt(h, 7)), "black pawn on column " + h);
        }
    }

    @Test
    void eachKnightHasTwoMoves() {
        assertEquals(2, legalMoveCount(pieceAt(2, 1)));
        assertEquals(2, legalMoveCount(pieceAt(7, 1)));
        assertEquals(2, legalMoveCount(pieceAt(2, 8)));
        assertEquals(2, legalMoveCount(pieceAt(7, 8)));
    }

    @Test
    void otherBackRankPiecesCannotMove() {
        int[] columns = {1, 3, 4, 5, 6, 8};
        for (int h : columns) {
            assertEquals(0, legalMoveCount(pieceAt(h, 1)), "white piece on column " + h);
            assertEquals(0, legalMoveCount(pieceAt(h, 8)), "black piece on column " + h);
        }
    }

    private int totalLegalMoves(boolean white) {
        int total = 0;
        for (int h = 1; h <= 8; h++) {
            for (int v = 1; v <= 8; v++) {
                Figure piece = pieceAt(h, v);
                if (piece != null && piece.isWhiteFigure() == white) {
                    total += legalMoveCount(piece);
                }
            }
        }
        return total;
    }
}