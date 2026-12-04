package summativeChess;

/** A human player is to move: clicks select and move pieces, and moves can be taken back. */
final class HumanTurnState implements GameState {

	@Override
	public void squareClicked(GameController controller, Square square) {
		controller.selectOrMove(square);
	}

	@Override
	public void undo(GameController controller) {
		controller.takeBackToHumanTurn();
	}
}
