package summativeChess;

public class Rook extends SlidingPiece {

	// Up, down, right, left
	private static final int[][] DIRECTIONS = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

	public Rook(boolean whiteFigure) {
		super(whiteFigure, "R", 4);
	}

	@Override
	protected int[][] directions() {
		return DIRECTIONS;
	}

}
