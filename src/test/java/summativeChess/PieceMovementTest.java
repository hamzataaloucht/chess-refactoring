package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Each piece alone on an empty board: how many squares can it reach? */
class PieceMovementTest extends BoardTestBase {

    @BeforeEach
    void startFromEmptyBoard() {
        clearBoard();
    }

    @Test
    void rookInTheCenterHasFourteenMoves() {
        assertEquals(14, legalMoveCount(place(new Rook(true), 4, 4)));
    }

    @Test
    void bishopInTheCenterHasThirteenMoves() {
        assertEquals(13, legalMoveCount(place(new Bishop(true), 4, 4)));
    }

    @Test
    void queenInTheCenterHasTwentySevenMoves() {
        assertEquals(27, legalMoveCount(place(new Queen(true), 4, 4)));
    }

    @Test
    void kingInTheCenterHasEightMoves() {
        assertEquals(8, legalMoveCount(place(new King(true), 4, 4)));
    }

    @Test
    void knightInTheCenterHasEightMoves() {
        assertEquals(8, legalMoveCount(place(new Knight(true), 4, 4)));
    }

    @Test
    void knightInTheCornerHasTwoMoves() {
        assertEquals(2, legalMoveCount(place(new Knight(true), 1, 1)));
    }
}
