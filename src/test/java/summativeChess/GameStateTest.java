package summativeChess;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** The phases of the game (State pattern) and what each one allows. */
class GameStateTest extends BoardTestBase {

    private GameController controller;

    @BeforeEach
    void createController() {
        controller = new GameController(board);
    }

    @Test
    void aNewGameStartsWithAHumanToMove() {
        assertTrue(controller.currentState() instanceof HumanTurnState);
    }

    @Test
    void itIsTheComputersTurnWhenTheSideToMoveIsAComputer() {
        board.setWhiteAI(true);

        assertTrue(controller.currentState() instanceof ComputerTurnState);
    }

    @Test
    void checkmateEndsTheGame() {
        playBackRankMate();

        assertTrue(controller.currentState() instanceof GameOverState);
    }

    @Test
    void piecesCannotBeMovedAfterTheGameIsOver() {
        playBackRankMate();

        click(7, 1);

        assertNull(board.getSelectedSquare());
    }

    @Test
    void theLastMoveCanBeTakenBackAfterTheGameIsOver() {
        Figure rook = playBackRankMate();

        controller.undo();

        assertFalse(board.isEndOfGame());
        assertSame(rook, pieceAt(1, 1));
        assertTrue(controller.currentState() instanceof HumanTurnState);
    }

    @Test
    void theStateFollowsTheBoardWhenANewGameStarts() {
        playBackRankMate();

        board.setEndOfGame(false);

        assertTrue(controller.currentState() instanceof HumanTurnState);
    }

    /** White plays Ra1-a8 mate against a king shut in by its own pawns. Returns the rook. */
    private Figure playBackRankMate() {
        clearBoard();
        place(new King(true), 7, 1);
        Figure rook = place(new Rook(true), 1, 1);
        place(new King(false), 7, 8);
        place(new Pawn(false), 6, 7);
        place(new Pawn(false), 7, 7);
        place(new Pawn(false), 8, 7);
        click(1, 1);
        click(1, 8);
        return rook;
    }

    private void click(int h, int v) {
        controller.squareClicked(board.getSquare(h, v));
    }
}
