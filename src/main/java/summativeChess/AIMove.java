/**
 * Thread which plays an ai turn
 * Date created: 10 January 2016
 * Last modified: 11 January 2016
 * @author Dennis Krasnov
 */
package summativeChess;

import java.util.ArrayList;
import java.util.List;

public class AIMove implements Runnable {

	private final Board board;
	// Scores the moves; null means it is chosen from the player's difficulty
	private final MoveEvaluator fixedEvaluator;
	// The evaluator used for the current turn
	private MoveEvaluator evaluator;

	/** A computer move that scores moves with the weights of the player's difficulty. */
	public AIMove(Board board) {
		this(board, null);
	}

	/** A computer move that scores moves with the given evaluator (Strategy pattern). */
	public AIMove(Board board, MoveEvaluator evaluator) {
		this.board = board;
		this.fixedEvaluator = evaluator;
	}

	/**
	 * Finds the best move, with its own wait time Dependency: Board,
	 * ChessFrame, ArrayList, Figure Date created: 10 January 2016 Last
	 * modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param none @return none @throws
	 */
	@Override
	public void run() {
		evaluator = chooseEvaluator();

		// Adds a "think" time for the computer
		try {
			int sleepTime = (int)(Math.random() * 10) + 10;
			for(int i = 0; i < sleepTime && !board.isEndOfGame(); i++) {
				Thread.sleep(100);
			}
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Tells the listeners the computer is thinking (the window locks the board)
		board.fireAiThinking(true);
		// Finds all of my figures
		ArrayList<Figure> myFigures = new ArrayList<Figure>();
		for (int h = 1; h <= 8; h++) {
			for (int v = 1; v <= 8; v++) {
				Figure figure = board.getSquare(h, v).getFigure();
				if (figure != null && figure.isWhiteFigure() == board.isWhiteMove()) {
					myFigures.add(figure);
				}
			}
		}

		// Finds all of his figure's moves
		List<Move> myMoves = new ArrayList<Move>();
		for (Figure f : myFigures) {
			if (f.getAllMoves(MoveFilter.VALID_MOVES, board) != null && f.getAllMoves(MoveFilter.VALID_MOVES, board).size() != 0) {
				myMoves.addAll(f.getAllMoves(MoveFilter.VALID_MOVES, board));
			}
		}
		// Sorts the moves from smallest to largest (largest = best move)
		myMoves = insertionSort(myMoves);

		// Tells the listeners the computer is done thinking (the window unlocks the board)
		board.fireAiThinking(false);
		if (!board.isEndOfGame()) {
			// Performs the last (best) move
			board.performMove(myMoves.get(myMoves.size() - 1));
		}
		board.fireBoardChanged();
	}

	/**
	 * Insertion sorts a list of moves Dependency: ArrayList, Move Date created:
	 * 18 December 2015 Last modified: 19 December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param list
	 *            list that will be sorted
	 * @return none
	 * @throws none
	 */
	public List<Move> insertionSort(List<Move> list) {
		List<Move> sortedMoves = new ArrayList<Move>();
		int i, j; // Indices in array
		for (j = 0; j < list.size(); j++) {
			int otherScore = evaluator.score(list.get(j));
			// Cycles through moves, finds location of "wall"
			for (i = 0; i < sortedMoves.size() && evaluator.score(sortedMoves.get(i)) < otherScore; i++) {
			}
			sortedMoves.add(i, list.get(j));
		}
		return sortedMoves;
	}

	/** Uses the given evaluator, or the weights of the difficulty of the side to move. */
	private MoveEvaluator chooseEvaluator() {
		if (fixedEvaluator != null) {
			return fixedEvaluator;
		}
		Player player = board.isWhiteMove() ? board.getWhitePlayer() : board.getBlackPlayer();
		return new WeightedMoveEvaluator(board, Difficulty.fromIndex(player.getDifficulty()));
	}
}
