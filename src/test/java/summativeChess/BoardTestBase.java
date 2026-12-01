package summativeChess;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;

/**
 * Parent class for tests that use the board.
 * The original code has only one shared board (a singleton),
 * so it is reset to the starting position before every test.
 */
abstract class BoardTestBase {

    private static final Board SHARED_BOARD = new Board();
    protected Board board;

    @BeforeEach
    void resetBoard() {
        board = SHARED_BOARD;
        board.setWhiteAI(false);
        board.setBlackAI(false);
        board.setWhiteMove(true);
        board.setEndOfGame(false);
        board.resetTurn();
        board.clearHistoryArray();
        board.resetPieceLocation();
    }

    /** Removes every piece from the board. */
    protected void clearBoard() {
        for (int h = 1; h <= 8; h++) {
            for (int v = 1; v <= 8; v++) {
                board.getSquare(h, v).setFigure(null);
            }
        }
    }

    /** Puts a piece on a square. Columns and rows go from 1 to 8 (e1 is 5, 1). */
    protected Figure place(Figure figure, int h, int v) {
        board.getSquare(h, v).setFigure(figure);
        return figure;
    }

    protected Figure pieceAt(int h, int v) {
        return board.getSquare(h, v).getFigure();
    }

    protected int legalMoveCount(Figure figure) {
        List<Move> moves = figure.getAllMoves(MoveFilter.VALID_MOVES, board);
        return moves == null ? 0 : moves.size();
    }
}
