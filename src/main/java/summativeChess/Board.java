/**
 * Frame which contains information about the program and project
 * Date created: 10 November 2015
 * Last modified: 11 January 2016
 * @author Dennis Krasnov
 */
package summativeChess;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Board {
	// Letter representatives of the columns of the board
	public static final char LETTERS[] = { ' ', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h' };

	// Grid which chess is played on
	private Square[][] grid;
	// Square currently selected by user
	private Square selectedSquare;
	// Who's turn is it in boolean
	private boolean whiteMove = true;
	// The history in moves
	private ArrayList<Move> moveHistory = new ArrayList<Move>();
	// The moves played, newest first, so they can be undone (Command pattern)
	private final Deque<MoveCommand> playedMoves = new ArrayDeque<MoveCommand>();
	// The history in StringBuilder
	private StringBuilder history = new StringBuilder();
	// Which turn it is
	private int turn = 1;

	// Player 1
	private Player whitePlayer;
	// Player 2
	private Player blackPlayer;

	// Is player 1 a computer
	private boolean whiteAI = false;
	// Is player 2 a computer
	private boolean blackAI = true;

	// Override string for the screamer?
	private String screamerText = null;
	// Is end of game
	private volatile boolean endOfGame;

	public boolean isEndOfGame() {
		return endOfGame;
	}

	public void setEndOfGame(boolean endOfGame) {
		this.endOfGame = endOfGame;
	}

	// Objects that want to know what happens in the game (Observer pattern)
	private final List<GameListener> listeners = new ArrayList<GameListener>();
	// Decides which piece a promoted pawn becomes; a queen unless the UI sets another handler
	private PromotionHandler promotionHandler = (square, white) -> square.setFigure(PieceFactory.create(PieceType.QUEEN, white));

	public Board() {
		// Initializing player with default values
		whitePlayer = new Player(1, "White pl.", -1, 00);
		// Initializing player with default values
		blackPlayer = new Player(2, "Black CPU", -1, 00);
		// Creating grid and squares
		grid = new Square[8][8];
		for (int h = 1; h <= 8; h++) {
			for (int v = 1; v <= 8; v++) {
				Square square = new Square(h, v);
				square.setUpPieces();
				grid[h - 1][v - 1] = square;
			}
		}
	}

	public void addListener(GameListener listener) {
		listeners.add(listener);
	}

	public void removeListener(GameListener listener) {
		listeners.remove(listener);
	}

	public void setPromotionHandler(PromotionHandler promotionHandler) {
		this.promotionHandler = promotionHandler;
	}

	private void fireMovePerformed(Move move) {
		for (GameListener listener : listeners) {
			listener.onMovePerformed(move);
		}
	}

	private void fireGameWon(boolean whiteWon) {
		for (GameListener listener : listeners) {
			listener.onGameWon(whiteWon);
		}
	}

	void fireBoardChanged() {
		for (GameListener listener : listeners) {
			listener.onBoardChanged();
		}
	}

	private void fireTurnChanged(boolean whiteToMove) {
		for (GameListener listener : listeners) {
			listener.onTurnChanged(whiteToMove);
		}
	}

	void fireAiThinking(boolean thinking) {
		for (GameListener listener : listeners) {
			listener.onAiThinking(thinking);
		}
	}

	public void addToTurn(int turn) {
		this.turn += turn;
	}

	/**
	 * Creates thread that plays turn by itself Dependency: ChessFrame, List,
	 * Move Date created: 10 November 2015 Last modified: 23 December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param none
	 * @return none
	 * @throws none
	 */
	public void aiTurn() {
		new Thread(new AIMove(this)).start();
	}

	public void clearHistory() {
		history.delete(0, history.length());
	}

	public void clearHistoryArray() {
		moveHistory.clear();
		playedMoves.clear();
	}

	/** True when there is a move to take back. */
	public boolean canUndo() {
		return !playedMoves.isEmpty();
	}

	/**
	 * Takes back the last move played (Command pattern). It does not start the computer's turn.
	 * The listeners are told that the board and the side to move changed.
	 *
	 * @return the move that was taken back, or null if no move was played
	 */
	public Move undoLastMove() {
		if (playedMoves.isEmpty()) {
			return null;
		}
		MoveCommand command = playedMoves.pop();
		command.undo();
		moveHistory.remove(moveHistory.size() - 1);
		selectedSquare = null;
		resetAllValidMoves();
		fireBoardChanged();
		// The side to move changed back: the window turns the board if rotation is on
		fireTurnChanged(whiteMove);
		return command.getMove();
	}

	public StringBuilder getHistory() {
		return history;
	}

	public ArrayList<Move> getMoveHistory() {
		return moveHistory;
	}

	/**
	 * Gets the next square from a starting point and a h and v (x, y) vector
	 * Dependency: Square Date created: 10 November 2015 Last modified: 15
	 * December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param square
	 *            the starting position
	 * @param hd
	 *            the distance moved horizontally (x axis)
	 * @param vd
	 *            the distance moved vertically (y axis)
	 * @return Square the new square that has been moved on
	 * @throws If
	 *             the new square is outside of the board, will return null
	 */
	public Square getNextSquare(Square square, int hd, int vd) {
		int h = square.getHPos() + hd;
		int v = square.getVPos() + vd;

		if (h > 8 || h < 1 || v > 8 || v < 1) {
			return null;
		}
		return getSquare(h, v);
	}

	public Player getWhitePlayer() {
		return whitePlayer;
	}

	public Player getBlackPlayer() {
		return blackPlayer;
	}

	public Square getSelectedSquare() {
		return selectedSquare;
	}

	public Square getSquare(int h, int v) {
		return grid[h - 1][v - 1];
	}

	public int getTurn() {
		return turn;
	}

	/**
	 * Checks every enemy move to see if it could hit square Dependency: List,
	 * Square, Figure, Move Date created: 10 November 2015 Last modified: 15
	 * December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param square
	 *            the field that is being checked if its under attack
	 * @param victimIsWhite
	 *            to update enemy moves
	 * @return boolean if the square is under attack or not
	 * @throws Will
	 *             ensure that there is an enemy moves to calculate from
	 */
	public boolean isUnderAttack(Square square, boolean victimIsWhite) {
		// List of current enemy moves
		List<Move> enemyMoves = new ArrayList<Move>();
		// Goes through each enemy figure and adds all of its valid moves
		for (int h = 0; h < 8; h++) {
			for (int v = 0; v < 8; v++) {
				Figure piece = grid[h][v].getFigure();
				if (piece != null && piece.isWhiteFigure() != victimIsWhite
						&& piece.getAllMoves(MoveFilter.ATTACKABLE_SQUARES, this) != null) {
					enemyMoves.addAll(piece.getAllMoves(MoveFilter.ATTACKABLE_SQUARES, this));
				}
			}
		}
		// Check to see if square is under attack by one of the enemy moves
		boolean isUnderFire = false;
		for (Move move : enemyMoves) {
			if (!isUnderFire && move.getDestination().equals(square)) {
				isUnderFire = true;
			}
		}
		return isUnderFire;
	}

	public boolean isWhiteMove() {
		return whiteMove;
	}

	/**
	 * Performs move, plays correct sound, will trigger promotion dialog,
	 * updates screamer text if necessary, will end game if turn is checkmate or
	 * stalemate; if AI, will make a queen automatically Dependency: ChessFrame,
	 * Move, Queen Date created: 10 November 2015 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov
	 * @param move
	 *            move that is going to get performed
	 * @return none
	 * @throws Will
	 *             not play sound if move does not specify the right type
	 */
	public void performMove(Move move) {

		// Moves the pieces and keeps the command so the move can be undone (Command pattern)
		MoveCommand command = new MoveCommand(this, move);
		command.execute();
		playedMoves.push(command);
		// Sets selected to nothing
		setSelectedSquare(null);
		// Adds move to move history
		getMoveHistory().add(move);

		// Promotion: the computer always takes a queen, a human is asked through the handler
		if (move.isPromotion()) {
			if ((whiteAI && whiteMove) || (blackAI && !whiteMove)) {
				move.getDestination().setFigure(PieceFactory.create(PieceType.QUEEN, whiteMove));
			} else {
				promotionHandler.promote(move.getDestination(), whiteMove);
			}
		}

		endOfGame = false;

		// Tell the listeners (sounds, window) that a move was played
		fireMovePerformed(move);
		
		// Sets screamer text if necessary
		screamerText = null;
		if (move.isCheckmate()) {
			screamerText = "Checkmate";
			fireGameWon(whiteMove);
			endOfGame = true;
		} else if (move.isCheck()) {
			screamerText = "Check";
		} else if (move.isStalemate()) {
			screamerText = "Stalemate";
			endOfGame = true;
		}

		move.getFigure().setHasMoven(true);

		if (!endOfGame) {
			switchTurn();
		} else {
			fireBoardChanged();
		}
	}

	/**
	 * Resets every pieces location, removes selected square Dependency: Square
	 * Date created: 10 November 2015 Last modified: 15 December 2015
	 * 
	 * @author Dennis Krasnov @param none @return none @throws
	 */
	public void resetPieceLocation() {
		for (Square[] row : grid) {
			for (Square square : row) {
				// Ensures that each figure is in its correct position
				square.setFigure(null);
				square.setUpPieces();
			}
		}
		selectedSquare = null;
	}

	public void resetTurn() {
		turn = 1;
	}

	public void setSelectedSquare(Square selectedSquare) {
		this.selectedSquare = selectedSquare;
	}

	public void setTurn(int turn) {
		this.turn = turn;
	}

	public void setWhiteMove(boolean whiteMove) {
		this.whiteMove = whiteMove;
	}

	/**
	 * Switches turn, resets valid move cache, plays ai turn if needed, rotates
	 * board if necessary Dependency: ChessFrame, Move, Queen Date created: 10
	 * November 2015 Last modified: 10 January 2015
	 * 
	 * @author Dennis Krasnov
	 * @param move
	 *            move that is going to get performed
	 * @return none
	 * @throws Will
	 *             not play sound if move does not specify the right type
	 */
	public void switchTurn() {

		whiteMove = !whiteMove; // Sets to opposite turn

		resetAllValidMoves(); // Ensures that valid moves will be updated

		if (whiteMove) { // If turn is now white, adds 1 turn (each player
							// moves
			// = 1 turn; starts with white)
			turn++;
		}

		if ((whiteAI && whiteMove) || (blackAI && !whiteMove)) {
			aiTurn();
		} else {
			// The window decides whether to rotate the board
			fireTurnChanged(whiteMove);
		}

	}

	/** Forgets the valid moves every piece has cached, so they are calculated again. */
	private void resetAllValidMoves() {
		for (Square[] row : grid) {
			for (Square square : row) {
				if (square.getFigure() != null) {
					square.getFigure().resetValidMoves();
				}
			}
		}
	}

	/**
	 * Finds the square that contains a figure Dependency: Square, Figure Date
	 * created: 10 November 2015 Last modified: 20 December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param fig
	 *            that is going to be matched with its square
	 * @return Square the square that contains the figure
	 * @throws If
	 *             no square was found, will return null
	 */
	public Square whereAmI(Figure fig) {
		for (Square[] row : grid) {
			for (Square square : row) {
				if (fig == square.getFigure()) {
					// Check if the figures are the same
					return square;
				}
			}
		}
		return null;
	}

	/**
	 * Plays out move, checks if that move is acceptable, rolls back to the
	 * board's original state Dependency: Square Date created: 4 January 2015
	 * Last modified: 10 January 2016
	 * 
	 * @author Dennis Krasnov @param move what will be validated @return boolean
	 *         is that move acceptable @throws
	 */
	public boolean isMoveValid(Move move) {
		boolean isValid = true;

		// Left castle
		if (move.getTypeOfTurn() == MoveType.CASTLE_LEFT) {
			// Cannot castle out of check
			if (isUnderAttack(move.getStart(), move.getFigure().isWhiteFigure())) {
				return false;
			}
			// Cannot castle into check, or jump over attacked square
			if (isUnderAttack(getNextSquare(move.getStart(), -1, 0), move.getFigure().isWhiteFigure())
					|| isUnderAttack(getNextSquare(move.getStart(), -2, 0), move.getFigure().isWhiteFigure())) {
				return false;
			}
		}
		// Right castle
		if (move.getTypeOfTurn() == MoveType.CASTLE_RIGHT) {
			// Cannot castle out of check
			if (isUnderAttack(move.getStart(), move.getFigure().isWhiteFigure())) {
				return false;
			}
			// Cannot castle into check, or jump over attacked square
			if (isUnderAttack(getNextSquare(move.getStart(), 1, 0), move.getFigure().isWhiteFigure())
					|| isUnderAttack(getNextSquare(move.getStart(), 2, 0), move.getFigure().isWhiteFigure())) {
				return false;
			}
		}

		// Move
		move.getStart().setFigure(null); // Clear old figure location
		move.getDestination().setFigure(move.getFigure()); // Set new figure
															// location

		// Finds my king's square
		Square myKingSquare = null;
		for (Square[] row : grid) {
			for (Square square : row) {
				if (square.getFigure() != null && square.getFigure() instanceof King
						&& square.getFigure().isWhiteFigure() == move.getFigure().isWhiteFigure()) {
					myKingSquare = square;
				}
			}
		}

		// Check if my king is under attack
		if (myKingSquare != null && isUnderAttack(myKingSquare, myKingSquare.getFigure().isWhiteFigure())) {
			isValid = false;
		} else {
			// Finds enemy king's square
			Square enemyKingSquare = null;
			for (Square[] row : grid) {
				for (Square square : row) {
					if (square.getFigure() != null && square.getFigure() instanceof King
							&& square.getFigure().isWhiteFigure() != move.getFigure().isWhiteFigure()) {
						enemyKingSquare = square;
					}
				}
			}
			// Check if enemy king is under attack, if it is: set move as check
			if (enemyKingSquare != null
					&& isUnderAttack(enemyKingSquare, enemyKingSquare.getFigure().isWhiteFigure())) {
				move.setCheck(true);
			}

			// To prevent recursion, check for checkmate and stalemate only for
			// the current player
			if (move.getFigure().isWhiteFigure() == whiteMove) {
				// List of valid enemy moves
				List<Move> enemyValidMoves = new ArrayList<Move>();
				for (Square[] row : grid) {
					for (Square square : row) {
						if (square.getFigure() != null && square.getFigure().isWhiteFigure() != whiteMove) {
							square.getFigure().resetValidMoves();
							List<Move> enemyFigureMoves = square.getFigure().getAllMoves(MoveFilter.VALID_MOVES, this);
							if (enemyFigureMoves != null) {
								enemyValidMoves.addAll(enemyFigureMoves);
							}
						}
					}
				}
				if (enemyValidMoves.size() == 0) {
					if (move.isCheck()) {
						// Checkmate if is also check
						move.setCheck(false);
						move.setCheckmate(true);
					} else {
						// Stalemate if enemy king is not under check
						move.setStalemate(true);
					}
				}
			}
		}

		// Roll back
		move.getStart().setFigure(move.getFigure());
		move.getDestination().setFigure(move.getEatenFigure());
		return isValid;
	}

	public String getScreamerText() {
		return screamerText;
	}

	void setScreamerText(String screamerText) {
		this.screamerText = screamerText;
	}

	public boolean isWhiteAI() {
		return whiteAI;
	}

	public void setWhiteAI(boolean whiteAI) {
		this.whiteAI = whiteAI;
	}

	public boolean isBlackAI() {
		return blackAI;
	}

	public void setBlackAI(boolean blackAI) {
		this.blackAI = blackAI;
	}

}
