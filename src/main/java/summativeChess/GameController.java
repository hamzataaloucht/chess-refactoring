package summativeChess;

/**
 * Handles what the player does on the board: the Controller of MVC.
 * The window (the view) only draws the board and passes the clicks here; this class decides
 * what a click means and changes the Board (the model). The code comes from Square.onClick,
 * so a Square is now only a piece of data again.
 */
public class GameController {

	private final Board board;

	public GameController(Board board) {
		this.board = board;
	}

	/**
	 * Selects, unselects or moves a piece, depending on what is already selected.
	 *
	 * @param square the square the player clicked
	 */
	public void squareClicked(Square square) {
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
}
