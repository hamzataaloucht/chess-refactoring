package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Observer pattern: the board tells its listeners what happens, without knowing who they are. */
class GameEventsTest extends BoardTestBase {

    /** A fake listener that only writes down the events it receives. */
    private static class RecordingListener implements GameListener {
        final List<String> events = new ArrayList<String>();

        @Override
        public void onMovePerformed(Move move) {
            events.add("move");
        }

        @Override
        public void onGameWon(boolean whiteWon) {
            events.add(whiteWon ? "won:white" : "won:black");
        }

        @Override
        public void onBoardChanged() {
            events.add("boardChanged");
        }

        @Override
        public void onTurnChanged(boolean whiteToMove) {
            events.add(whiteToMove ? "turn:white" : "turn:black");
        }
    }

    private RecordingListener listener;

    @BeforeEach
    void addListener() {
        listener = new RecordingListener();
        board.addListener(listener);
    }

    @AfterEach
    void removeListener() {
        // The board is shared by all tests, so leave it as we found it
        board.removeListener(listener);
        board.setPromotionHandler((square, white) -> square.setFigure(new Queen(white)));
    }

    @Test
    void normalMoveAnnouncesTheMoveAndTheNextTurn() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));   // e2-e4

        assertEquals(List.of("move", "turn:black"), listener.events);
    }

    @Test
    void checkmateAnnouncesTheWinner() {
        clearBoard();
        place(new King(false), 8, 8);
        place(new Pawn(false), 7, 7);
        place(new Pawn(false), 8, 7);
        place(new King(true), 5, 1);
        Figure rook = place(new Rook(true), 1, 1);

        board.performMove(moveTo(rook, 1, 8));   // Ra8 mate

        assertEquals(List.of("move", "won:white", "boardChanged"), listener.events);
    }

    @Test
    void promotionAsksTheHandler() {
        clearBoard();
        place(new King(true), 5, 1);
        place(new King(false), 5, 8);
        Figure pawn = place(new Pawn(true), 1, 7);
        List<String> asked = new ArrayList<String>();
        board.setPromotionHandler((square, white) -> {
            asked.add("asked");
            square.setFigure(new Knight(white));
        });

        board.performMove(moveTo(pawn, 1, 8));

        assertEquals(List.of("asked"), asked);
        assertTrue(pieceAt(1, 8) instanceof Knight);
    }

    @Test
    void removedListenerHearsNothing() {
        board.removeListener(listener);

        board.performMove(moveTo(pieceAt(5, 2), 5, 4));

        assertTrue(listener.events.isEmpty());
    }

    @Test
    void undoAnnouncesTheChangedBoardAndTheTurn() {
        board.performMove(moveTo(pieceAt(5, 2), 5, 4));
        listener.events.clear();

        board.undoLastMove();

        assertEquals(List.of("boardChanged", "turn:white"), listener.events);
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
