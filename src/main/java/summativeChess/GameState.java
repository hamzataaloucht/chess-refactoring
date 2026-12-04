package summativeChess;

/**
 * One phase of the game (State pattern). The GameController does not check flags any more:
 * it asks its current state what a click or an undo means in this phase.
 */
interface GameState {

	/** What a click on a square does in this phase. */
	void squareClicked(GameController controller, Square square);

	/** What the undo action does in this phase. */
	void undo(GameController controller);
}
