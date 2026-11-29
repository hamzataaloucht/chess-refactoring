package summativeChess;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoardSmokeTest extends BoardTestBase {

    @Test
    void newBoardHasWhiteKingOnE1() {
        Figure piece = pieceAt(5, 1);

        assertTrue(piece instanceof King);
        assertTrue(piece.isWhiteFigure());
    }
}
