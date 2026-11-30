package summativeChess;

/**
 * Which moves to ask a piece for. Replaces the integer constants that used to be in Move.
 */
public enum MoveFilter {
    /** Every square the piece could reach, even if the move is illegal */
    ALL_POSSIBILITIES,
    /** Only legal moves (the own king is not left in check) */
    VALID_MOVES,
    /** Only the squares the piece attacks or protects */
    ATTACKABLE_SQUARES
}
