package summativeChess;

/**
 * Playing one move on the board (Command pattern). The Board creates a MoveCommand for each
 * move it performs and keeps it, so the move can be taken back later. Before moving, the
 * command remembers what undo needs: whose turn it was, the turn number, the text above the
 * history and whether the piece had already moved (for castling).
 */
final class MoveCommand implements GameCommand {

	private final Board board;
	private final Move move;

	// The game before the move, to put it back on undo
	private boolean figureHadMoved;
	private int turnBefore;
	private boolean whiteMoveBefore;
	private String screamerTextBefore;

	MoveCommand(Board board, Move move) {
		this.board = board;
		this.move = move;
	}

	Move getMove() {
		return move;
	}

	/** Moves the piece, and the rook too when the move is a castle. */
	@Override
	public void execute() {
		figureHadMoved = move.getFigure().isHasMoven();
		turnBefore = board.getTurn();
		whiteMoveBefore = board.isWhiteMove();
		screamerTextBefore = board.getScreamerText();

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

	/**
	 * Puts the pieces back where they were. A taken piece comes back, a castling rook goes back
	 * to its corner, and a promoted pawn becomes a pawn again (the move still holds the pawn).
	 */
	@Override
	public void undo() {
		if (move.getTypeOfTurn() == MoveType.CASTLE_LEFT) {
			board.getNextSquare(move.getStart(), -4, 0).setFigure(board.getNextSquare(move.getStart(), -1, 0).getFigure());
			board.getNextSquare(move.getStart(), -1, 0).setFigure(null);
		}
		if (move.getTypeOfTurn() == MoveType.CASTLE_RIGHT) {
			board.getNextSquare(move.getStart(), 3, 0).setFigure(board.getNextSquare(move.getStart(), 1, 0).getFigure());
			board.getNextSquare(move.getStart(), 1, 0).setFigure(null);
		}
		move.getStart().setFigure(move.getFigure());
		move.getDestination().setFigure(move.getEatenFigure());
		move.getFigure().setHasMoven(figureHadMoved);

		board.setTurn(turnBefore);
		board.setWhiteMove(whiteMoveBefore);
		board.setScreamerText(screamerTextBefore);
		board.setEndOfGame(false);
	}
}
