package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * What happens when the player clicks on squares: selecting a piece, moving it,
 * changing or cancelling the selection. The clicks go through the GameController,
 * like they do in the game window.
 */
class GameControllerTest extends BoardTestBase {

    private GameController controller;

    @BeforeEach
    void createController() {
        controller = new GameController(board);
    }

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

    @Test
    void clicksAreIgnoredDuringTheComputersTurn() {
        board.setWhiteAI(true);

        click(5, 2);

        assertNull(board.getSelectedSquare());
    }

    @Test
    void clicksAreIgnoredWhenTheGameIsOver() {
        board.setEndOfGame(true);

        click(5, 2);

        assertNull(board.getSelectedSquare());
    }

    @Test
    void undoTakesBackTheLastMoveBetweenTwoPlayers() {
        Figure pawn = pieceAt(5, 2);
        click(5, 2);
        click(5, 4);

        controller.undo();

        assertSame(pawn, pieceAt(5, 2));
        assertTrue(board.isWhiteMove());
    }

    @Test
    void againstTheComputerUndoAlsoTakesBackTheComputersMove() {
        click(5, 2);
        click(5, 4);
        click(5, 7);
        click(5, 5);
        board.setBlackAI(true);

        controller.undo();

        assertTrue(board.getMoveHistory().isEmpty());
        assertTrue(board.isWhiteMove());
    }

    @Test
    void undoDoesNothingDuringTheComputersTurn() {
        click(5, 2);
        click(5, 4);
        board.setBlackAI(true);

        controller.undo();

        assertEquals(1, board.getMoveHistory().size());
    }

    @Test
    void undoDoesNothingWhenOnlyTheComputerHasPlayed() {
        click(5, 2);
        click(5, 4);
        board.setWhiteAI(true);

        controller.undo();

        assertEquals(1, board.getMoveHistory().size());
    }

    private void click(int h, int v) {
        controller.squareClicked(board.getSquare(h, v));
    }
}
