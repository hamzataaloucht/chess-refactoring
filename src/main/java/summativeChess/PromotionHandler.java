package summativeChess;

/**
 * Decides which piece a pawn becomes when it reaches the last row.
 * The board asks this handler instead of opening a window itself.
 */
@FunctionalInterface
public interface PromotionHandler {

    /** Puts the chosen piece on the square where the pawn arrived. */
    void promote(Square square, boolean white);
}
