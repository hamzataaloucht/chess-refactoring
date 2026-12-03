package summativeChess;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * What happens when the player clicks on squares: selecting a piece, moving it,
 * changing or cancelling the selection.
 */
class BoardClickTest extends BoardTestBase {

    @Test
    void clickingOwnPieceSelectsIt() {
        click(5, 2);

        assertSame(board.getSquare(5, 2), board.getSelectedSquare());
    }

    @Test
    void clickingTheSelectedSquareAgainUnselectsIt() {
        click(5, 2);
        click(5, 2);

        assertNull(board.getSelectedSquare());
    }

    @Test
    void clickingAReachableSquareMovesTheSelectedPiece() {
        Figure pawn = pieceAt(5, 2);

        click(5, 2);
        click(5, 4);

        assertSame(pawn, pieceAt(5, 4));
        assertNull(pieceAt(5, 2));
        assertNull(board.getSelectedSquare());
        assertTrue(!board.isWhiteMove());
    }

    @Test
    void clickingAnotherOwnPieceChangesTheSelection() {
        click(5, 2);
        click(4, 2);

        assertSame(board.getSquare(4, 2), board.getSelectedSquare());
    }

    @Test
    void clickingAnEnemyPieceSelectsNothing() {
        click(5, 7);

        assertNull(board.getSelectedSquare());
    }

    @Test
    void clickingASquareThePieceCannotReachCancelsTheSelection() {
        Figure pawn = pieceAt(5, 2);

        click(5, 2);
        click(5, 5);

        assertNull(board.getSelectedSquare());
        assertSame(pawn, pieceAt(5, 2));
    }

    private void click(int h, int v) {
        board.getSquare(h, v).onClick(board);
    }
}
