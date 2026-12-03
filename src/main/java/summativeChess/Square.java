package summativeChess;

import java.util.List;

public class Square {
	private int hPos;
	private int vPos;
	private Figure figure;

	public Square(int hPos, int vPos) {
		this.hPos = hPos;
		this.vPos = vPos;
	}

	public Figure getFigure() {
		return figure;
	}

	public char getHName() {
		return Board.LETTERS[hPos];
	}

	public int getHPos() {
		return hPos;
	}

	public int getVPos() {
		return vPos;
	}

	public boolean isBlack() {
		boolean evenRow = vPos % 2 == 0;
		boolean evenCol = hPos % 2 == 0;
		return !(evenRow ^ evenCol);
	}

	public void setFigure(Figure figure) {
		this.figure = figure;
	}

	public void setHPos(int hPos) {
		this.hPos = hPos;
	}

	/**
	 * Sets the correct figure for the square Dependency: (every) Figure
	 * Date created: 10 January 2016 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param none @return none @throws
	 */
	public void setUpPieces() {
		Figure piece = PieceFactory.startingPiece(getHPos(), getVPos());
		if (piece != null) {
			setFigure(piece);
		}
	}

	public void setVPos(int vPos) {
		this.vPos = vPos;
	}

	public boolean squareIsInList(List<Square> listOfSquares) {
		for (Square r : listOfSquares) {
			if (r.hPos == hPos && r.vPos == vPos) {
				return true;
			}
		}
		return false;
	}

}
