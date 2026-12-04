package summativeChess;

/** The computer is choosing its move: the board does not react until it has played. */
final class ComputerTurnState implements GameState {

	@Override
	public void squareClicked(GameController controller, Square square) {
		// Ignored: it is not the player's turn
	}

	@Override
	public void undo(GameController controller) {
		// Ignored: the computer's move is not finished yet
	}
}
