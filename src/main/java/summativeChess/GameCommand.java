package summativeChess;

/**
 * An action on the game, kept as an object (Command pattern).
 */
public interface GameCommand {

	/** Does the action. */
	void execute();
}
