package summativeChess;

/** Checkmate or stalemate: pieces cannot be moved, but the last move can be taken back. */
final class GameOverState implements GameState {

	@Override
	public void squareClicked(GameController controller, Square square) {
		// Ignored: the game is finished
	}

	@Override
	public void undo(GameController controller) {
		controller.takeBackToHumanTurn();
	}
}
