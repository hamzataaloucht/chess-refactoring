package summativeChess;

/**
 * The kind of a move. Replaces the integer constants that used to be in Move.
 */
public enum MoveType {
    /** A move onto a square held by a piece of the same colour (never legal, used to find protected squares) */
    ALLIED_ATTACK,
    /** A move to an empty square */
    MOVE,
    /** A move that captures an enemy piece */
    ATTACK,
    /** Castling on the queen side (king goes to column c) */
    CASTLE_LEFT,
    /** Castling on the king side (king goes to column g) */
    CASTLE_RIGHT
}
