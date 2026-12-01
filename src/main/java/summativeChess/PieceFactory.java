package summativeChess;

/**
 * The only place that creates chess pieces (Factory pattern).
 * Code that needs a piece asks the factory instead of calling new King(...), new Queen(...), etc.
 */
public final class PieceFactory {

    private PieceFactory() {
        // only static methods
    }

    /** Creates a new piece of the given kind and colour. */
    public static Figure create(PieceType type, boolean white) {
        switch (type) {
        case KING:
            return new King(white);
        case QUEEN:
            return new Queen(white);
        case ROOK:
            return new Rook(white);
        case BISHOP:
            return new Bishop(white);
        case KNIGHT:
            return new Knight(white);
        default:
            return new Pawn(white);
        }
    }

    /**
     * Returns the piece that stands on a square at the start of a game,
     * or null if the square starts empty. Columns and rows go from 1 to 8.
     */
    public static Figure startingPiece(int h, int v) {
        if (v == 2) {
            return create(PieceType.PAWN, true);
        }
        if (v == 7) {
            return create(PieceType.PAWN, false);
        }
        if (v == 1) {
            return create(backRankPiece(h), true);
        }
        if (v == 8) {
            return create(backRankPiece(h), false);
        }
        return null;
    }

    /** The piece on column h of the first or last row: rook, knight, bishop, queen, king, bishop, knight, rook. */
    private static PieceType backRankPiece(int h) {
        switch (h) {
        case 1:
        case 8:
            return PieceType.ROOK;
        case 2:
        case 7:
            return PieceType.KNIGHT;
        case 3:
        case 6:
            return PieceType.BISHOP;
        case 4:
            return PieceType.QUEEN;
        default:
            return PieceType.KING;
        }
    }
}
