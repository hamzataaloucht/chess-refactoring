package summativeChess;

/**
 * Playing one move on the board (Command pattern). The Board creates a MoveCommand for each
 * move it performs, so the code that moves the pieces is in one place.
 */
final class MoveCommand implements GameCommand {

	private final Board board;
	private final Move move;

	MoveCommand(Board board, Move move) {
		this.board = board;
		this.move = move;
	}

	/** Moves the piece, and the rook too when the move is a castle. */
	@Override
	public void execute() {
		// Clear old figure location
		move.getStart().setFigure(null);
		// Set new figure location
		move.getDestination().setFigure(move.getFigure());
		// Check for castle left
		if (move.getTypeOfTurn() == MoveType.CASTLE_LEFT) {
			board.getNextSquare(move.getStart(), -1, 0).setFigure(board.getNextSquare(move.getStart(), -4, 0).getFigure());
			board.getNextSquare(move.getStart(), -4, 0).setFigure(null);
		}
		// Check for castle right
		if (move.getTypeOfTurn() == MoveType.CASTLE_RIGHT) {
			board.getNextSquare(move.getStart(), 1, 0).setFigure(board.getNextSquare(move.getStart(), 3, 0).getFigure());
			board.getNextSquare(move.getStart(), 3, 0).setFigure(null);
		}
	}
}
