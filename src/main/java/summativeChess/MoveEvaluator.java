package summativeChess;

/**
 * Gives a score to a move the computer player could play; the highest score is played
 * (Strategy pattern). WeightedMoveEvaluator is the scoring of the original game.
 */
public interface MoveEvaluator {

	/** Returns the score of the move: higher is better. */
	int score(Move move);
}
