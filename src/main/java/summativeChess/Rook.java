package summativeChess;

import java.util.ArrayList;
import java.util.List;

public class Rook extends Figure {

	public Rook(boolean whiteFigure) {
		super(whiteFigure, "R", false, 4);
	}

	@Override
	protected List<Move> getAllPossibilities(Board board) {

		Square currentSquare = board.whereAmI(this);

		List<Move> possibilities = new ArrayList<Move>();

		addLineToList(possibilities, currentSquare, 0, 1, board); // Up
		addLineToList(possibilities, currentSquare, 0, -1, board); // Down
		addLineToList(possibilities, currentSquare, 1, 0, board); // Right
		addLineToList(possibilities, currentSquare, -1, 0, board); // Left

		return possibilities;
	}

}
