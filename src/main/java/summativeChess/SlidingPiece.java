package summativeChess;

import java.util.ArrayList;
import java.util.List;

/**
 * A piece that moves any number of squares in straight lines: the rook, the bishop and the queen
 * (Template Method pattern). This class does the work of following each line until something
 * blocks it; each subclass only says which directions it can move in.
 */
public abstract class SlidingPiece extends Figure {

	protected SlidingPiece(boolean whiteFigure, String code, int score) {
		super(whiteFigure, code, false, score);
	}

	/**
	 * The directions this piece moves in, as {column step, row step} pairs.
	 * For example {0, 1} is up and {1, 1} is up-right.
	 */
	protected abstract int[][] directions();

	/** The template method: the same steps for every sliding piece, only the directions change. */
	@Override
	protected final List<Move> getAllPossibilities(Board board) {
		Square currentSquare = board.whereAmI(this);
		List<Move> possibilities = new ArrayList<Move>();
		for (int[] direction : directions()) {
			addLineToList(possibilities, currentSquare, direction[0], direction[1], board);
		}
		return possibilities;
	}
}
