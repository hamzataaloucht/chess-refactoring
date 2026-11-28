package summativeChess;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoardSmokeTest {

    @Test
    void newBoardHasWhiteKingOnE1() {
        Figure piece = Board.getBoard().getSquare(5, 1).getFigure();

        assertTrue(piece instanceof King);
        assertTrue(piece.isWhiteFigure());
    }
}
