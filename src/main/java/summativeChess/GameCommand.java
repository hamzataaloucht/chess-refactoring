package summativeChess;

/**
 * An action on the game that can be done and taken back (Command pattern).
 */
public interface GameCommand {

	/** Does the action. */
	void execute();

	/** Takes the action back, leaving the game as it was before execute. */
	void undo();
}
