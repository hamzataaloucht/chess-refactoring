package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

/** Template Method: rook, bishop and queen share one algorithm and differ only by their directions. */
class SlidingPieceTest {

    @Test
    void rookBishopAndQueenAreSlidingPieces() {
        assertTrue(new Rook(true) instanceof SlidingPiece);
        assertTrue(new Bishop(true) instanceof SlidingPiece);
        assertTrue(new Queen(true) instanceof SlidingPiece);
    }

    @Test
    void queenReachesExactlyWhatARookAndABishopReachOnAnEmptyBoard() {
        for (int h = 1; h <= 8; h++) {
            for (int v = 1; v <= 8; v++) {
                Set<String> rookAndBishop = reachable(new Rook(true), h, v, false);
                rookAndBishop.addAll(reachable(new Bishop(true), h, v, false));
                assertEquals(rookAndBishop, reachable(new Queen(true), h, v, false), "square " + h + "," + v);
            }
        }
    }

    @Test
    void queenReachesExactlyWhatARookAndABishopReachWithPiecesInTheWay() {
        Set<String> rookAndBishop = reachable(new Rook(true), 4, 4, true);
        rookAndBishop.addAll(reachable(new Bishop(true), 4, 4, true));
        assertEquals(rookAndBishop, reachable(new Queen(true), 4, 4, true));
    }

    /** Squares the piece can legally reach from (h, v), alone or among a few blocking pieces. */
    private Set<String> reachable(Figure piece, int h, int v, boolean withBlockers) {
        Board board = new Board();
        board.setWhiteAI(false);
        board.setBlackAI(false);
        for (int col = 1; col <= 8; col++) {
            for (int row = 1; row <= 8; row++) {
                board.getSquare(col, row).setFigure(null);
            }
        }
        if (withBlockers) {
            board.getSquare(4, 6).setFigure(new Pawn(true));    // own piece above
            board.getSquare(6, 6).setFigure(new Pawn(false));   // enemy piece on a diagonal
            board.getSquare(2, 4).setFigure(new Knight(false)); // enemy piece on the left
        }
        board.getSquare(h, v).setFigure(piece);
        Set<String> squares = new HashSet<String>();
        List<Move> moves = piece.getAllMoves(MoveFilter.VALID_MOVES, board);
        if (moves != null) {
            for (Move move : moves) {
                squares.add(move.getDestination().getHPos() + "," + move.getDestination().getVPos());
            }
        }
        return squares;
    }
}
