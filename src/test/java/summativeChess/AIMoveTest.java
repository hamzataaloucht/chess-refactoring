package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Checks the moves the computer player picks in simple positions, for every difficulty.
 * The scores have some randomness, so each position has one move that is clearly the best.
 * Each AI move waits one to two seconds before playing, so these tests are slower.
 */
class AIMoveTest extends BoardTestBase {

    private static final int DIFFICULTY_COUNT = 4;

    @Test
    void takesAQueenThatNobodyDefends() {
        for (int difficulty = 0; difficulty < DIFFICULTY_COUNT; difficulty++) {
            createBoard();
            clearBoard();
            place(new King(true), 8, 1);
            Figure rook = place(new Rook(true), 1, 1);
            place(new King(false), 5, 8);
            place(new Queen(false), 1, 5);
            board.getWhitePlayer().setDifficulty(difficulty);

            new AIMove(board).run();

            assertSame(rook, pieceAt(1, 5), "difficulty " + difficulty);
            assertNull(pieceAt(1, 1), "difficulty " + difficulty);
        }
    }

    @Test
    void playsMateInOneWhenItExists() {
        for (int difficulty = 0; difficulty < DIFFICULTY_COUNT; difficulty++) {
            createBoard();
            clearBoard();
            place(new King(true), 7, 1);
            Figure rook = place(new Rook(true), 1, 1);
            place(new King(false), 7, 8);
            place(new Pawn(false), 6, 7);
            place(new Pawn(false), 7, 7);
            place(new Pawn(false), 8, 7);
            board.getWhitePlayer().setDifficulty(difficulty);

            new AIMove(board).run();

            assertSame(rook, pieceAt(1, 8), "difficulty " + difficulty);
            assertTrue(board.isEndOfGame(), "difficulty " + difficulty);
        }
    }

    @Test
    void playsForBlackWhenItIsBlacksTurn() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        board.getBlackPlayer().setDifficulty(3);

        new AIMove(board).run();

        assertTrue(board.isWhiteMove());
        assertEquals(2, board.getMoveHistory().size());
        assertFalse(board.getMoveHistory().get(1).getFigure().isWhiteFigure());
    }

    @Test
    void playsTheMoveWithTheBestScoreFromTheGivenEvaluator() {
        Figure pawn = pieceAt(1, 2);
        MoveEvaluator likesA3 = move -> move.getDestination() == board.getSquare(1, 3) ? 100 : 0;

        new AIMove(board, likesA3).run();

        assertSame(pawn, pieceAt(1, 3));
        assertNull(pieceAt(1, 2));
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
