package summativeChess;

import java.util.ArrayList;
import java.util.List;

public class King extends Figure {

	public King(boolean whiteFigure) {
		super(whiteFigure, "K", true, 16);
	}

	@Override
	protected List<Move> getAllPossibilities(Board board) {

		Square currentSquare = board.whereAmI(this);
		int turn = board.getTurn();

		List<Move> possibilities = new ArrayList<Move>();

		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, 0, 1), turn); // Up
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, 1, 1), turn); // Up-Right
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, -1, 1), turn); // Up-Left
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, 1, 0), turn); // Right
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, -1, 0), turn); // Left
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, 1, -1), turn); // Down-Right
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, -1, -1), turn); // Down-Left
		addIfOnBoard(possibilities, currentSquare, board.getNextSquare(currentSquare, 0, -1), turn); // Down

		// Castling
		if (!isHasMoven() && (currentSquare == board.getSquare(5, 1) || currentSquare == board.getSquare(5, 8))) {
			// Left castle
			Figure leftRook = board.getNextSquare(currentSquare, -4, 0).getFigure();
			if (leftRook != null && !leftRook.isHasMoven() && leftRook instanceof Rook) {
				// Check for empty squares
				if (board.getNextSquare(currentSquare, -1, 0).getFigure() == null
						&& board.getNextSquare(currentSquare, -2, 0).getFigure() == null
						&& board.getNextSquare(currentSquare, -3, 0).getFigure() == null) {
					// Adding if qualifies
					Move castleLeftMove = new Move(this, currentSquare,
							board.getNextSquare(currentSquare, -2, 0), turn);
					castleLeftMove.setTypeOfTurn(MoveType.CASTLE_LEFT);
					possibilities.add(castleLeftMove);
				}

			}
			// Right castle
			Figure rightRook = board.getNextSquare(currentSquare, 3, 0).getFigure();
			if (rightRook != null && !rightRook.isHasMoven() && rightRook instanceof Rook) {
				// Check for empty squares
				if (board.getNextSquare(currentSquare, 1, 0).getFigure() == null
						&& board.getNextSquare(currentSquare, 2, 0).getFigure() == null) {
					// Checking for attacks

					// Adding if qualifies
					Move castleRightMove = new Move(this, currentSquare,
							board.getNextSquare(currentSquare, 2, 0), turn);
					castleRightMove.setTypeOfTurn(MoveType.CASTLE_RIGHT);
					possibilities.add(castleRightMove);
				}
			}

		}

		return possibilities;
	}

}
