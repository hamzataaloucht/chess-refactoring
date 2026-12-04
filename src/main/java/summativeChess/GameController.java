package summativeChess;

/**
 * Handles what the player does on the board: the Controller of MVC.
 * The window (the view) only draws the board and passes the clicks here; this class decides
 * what a click means and changes the Board (the model). The code comes from Square.onClick,
 * so a Square is now only a piece of data again.
 *
 * What a click or an undo does depends on the phase of the game, which is a GameState object
 * (State pattern).
 */
public class GameController {

	private final Board board;

	// The phases of the game (State pattern)
	private final GameState humanTurn = new HumanTurnState();
	private final GameState computerTurn = new ComputerTurnState();
	private final GameState gameOver = new GameOverState();

	public GameController(Board board) {
		this.board = board;
	}

	/**
	 * The current phase of the game. It is worked out from the board each time, so it is never
	 * out of date, also after a new game or a loaded game.
	 */
	GameState currentState() {
		if (board.isEndOfGame()) {
			return gameOver;
		}
		if (isComputerTurn()) {
			return computerTurn;
		}
		return humanTurn;
	}

	/**
	 * Handles a click on a square; the current state decides what it does.
	 *
	 * @param square the square the player clicked
	 */
	public void squareClicked(Square square) {
		currentState().squareClicked(this, square);
	}

	/**
	 * Selects, unselects or moves a piece, depending on what is already selected.
	 *
	 * @param square the square the player clicked
	 */
	void selectOrMove(Square square) {
		// The piece on the clicked square
		Figure figure = square.getFigure();

		// Already selected square
		Square alreadySelected = board.getSelectedSquare();
		if (alreadySelected != null) {
			// Unselect when click on an already selected square
			if (square == alreadySelected) {
				board.setSelectedSquare(null);
			} else {
				// Move figure
				Figure fig = alreadySelected.getFigure();
				Move myMove = null;
				for (Move move : fig.getAllMoves(MoveFilter.VALID_MOVES, board)) {
					if (myMove == null && move.getDestination().equals(square)) {
						myMove = move;
					}
				}
				if (myMove != null) {
					// Goes through with the turn
					board.performMove(myMove);
				} else {
					if (figure != null && figure.isWhiteFigure() == board.isWhiteMove()
							&& (fig.getAllMoves(MoveFilter.VALID_MOVES, board) != null)) {
						// Switches selected
						board.setSelectedSquare(square);
					} else {
						// Cancels selected
						board.setSelectedSquare(null);
					}
				}
			}
		} else if (figure != null && figure.isWhiteFigure() == board.isWhiteMove()) {
			// Switch selected if one has been already selected
			board.setSelectedSquare(square);
			if (figure.getAllMoves(MoveFilter.VALID_MOVES, board) == null) {
				board.setSelectedSquare(null);
			}
		}
	}

	/**
	 * Takes back moves until it is a human player's turn again; the current state decides if
	 * this is allowed. Against the computer this undoes the computer's answer and the player's
	 * own move.
	 */
	public void undo() {
		currentState().undo(this);
	}

	/**
	 * Takes back moves until the last move taken back was played by a human. Does nothing when
	 * no human move was played yet.
	 */
	void takeBackToHumanTurn() {
		if (!hasHumanMove()) {
			return;
		}
		Move undone;
		do {
			undone = board.undoLastMove();
		} while (undone != null && playedByComputer(undone));
	}

	private boolean hasHumanMove() {
		for (Move move : board.getMoveHistory()) {
			if (!playedByComputer(move)) {
				return true;
			}
		}
		return false;
	}

	private boolean playedByComputer(Move move) {
		return move.getFigure().isWhiteFigure() ? board.isWhiteAI() : board.isBlackAI();
	}

	/** True when the side to move is played by the computer. */
	boolean isComputerTurn() {
		return board.isWhiteMove() ? board.isWhiteAI() : board.isBlackAI();
	}
}
