package summativeChess;

/**
 * Something that wants to be told what happens in the game (Observer pattern).
 * The board calls these methods without knowing who is listening.
 * Every method has an empty default, so a listener only writes the ones it needs.
 */
public interface GameListener {

    /** A move was played on the board. */
    default void onMovePerformed(Move move) {
    }

    /** A player won by checkmate. */
    default void onGameWon(boolean whiteWon) {
    }

    /** The board changed and should be drawn again. */
    default void onBoardChanged() {
    }

    /** It is now the other player's turn. */
    default void onTurnChanged(boolean whiteToMove) {
    }

    /** The computer started or stopped thinking about its move. */
    default void onAiThinking(boolean thinking) {
    }
}
