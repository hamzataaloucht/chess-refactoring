package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.IdentityHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Checks the moves the computer player picks in simple positions, for every difficulty.
 * The scores have some randomness, so each position has one move that is clearly the best.
 * The tests choose a move directly, so they skip the turn delay and leave the board in place.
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
            Figure queen = place(new Queen(false), 1, 5);
            board.getWhitePlayer().setDifficulty(difficulty);

            Move choice = new AIMove(board).chooseMove().orElseThrow();

            assertSame(rook, choice.getFigure(), "difficulty " + difficulty);
            assertSame(queen, choice.getEatenFigure(), "difficulty " + difficulty);
            assertSame(board.getSquare(1, 5), choice.getDestination(), "difficulty " + difficulty);
            assertSame(rook, pieceAt(1, 1));
            assertSame(queen, pieceAt(1, 5));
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

            Move choice = new AIMove(board).chooseMove().orElseThrow();

            assertSame(rook, choice.getFigure(), "difficulty " + difficulty);
            assertSame(board.getSquare(1, 8), choice.getDestination(), "difficulty " + difficulty);
            assertTrue(choice.isCheckmate(), "difficulty " + difficulty);
        }
    }

    @Test
    void playsForBlackWhenItIsBlacksTurn() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        board.getBlackPlayer().setDifficulty(3);

        Move choice = new AIMove(board).chooseMove().orElseThrow();

        assertFalse(choice.getFigure().isWhiteFigure());
        assertFalse(board.isWhiteMove());
        assertEquals(1, board.getMoveHistory().size());
    }

    @Test
    void playsTheMoveWithTheBestScoreFromTheGivenEvaluator() {
        Figure pawn = pieceAt(1, 2);
        MoveEvaluator likesA3 = move -> move.getDestination() == board.getSquare(1, 3) ? 100 : 0;

        Move choice = new AIMove(board, likesA3).chooseMove().orElseThrow();

        assertSame(pawn, choice.getFigure());
        assertSame(board.getSquare(1, 3), choice.getDestination());
        assertSame(pawn, pieceAt(1, 2));
        assertNull(pieceAt(1, 3));
    }

    @Test
    void scoresEveryCandidateExactlyOnce() {
        Map<Move, Integer> calls = new IdentityHashMap<>();
        MoveEvaluator evaluator = move -> calls.merge(move, 1, Integer::sum);

        assertTrue(new AIMove(board, evaluator).chooseMove().isPresent());

        assertEquals(20, calls.size());
        assertTrue(calls.values().stream().allMatch(count -> count == 1));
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
