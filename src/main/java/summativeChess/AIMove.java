/**
 * Thread which plays an ai turn
 * Date created: 10 January 2016
 * Last modified: 11 January 2016
 * @author Dennis Krasnov
 */
package summativeChess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class AIMove implements Runnable {

	private final Board board;
	// Scores the moves; null means it is chosen from the player's difficulty
	private final MoveEvaluator fixedEvaluator;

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
		MoveEvaluator evaluator = chooseEvaluator();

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
		Optional<Move> bestMove;
		try {
			bestMove = chooseMove(evaluator);
		} finally {
			board.fireAiThinking(false);
		}
		if (!board.isEndOfGame()) {
			bestMove.ifPresent(board::performMove);
		}
		board.fireBoardChanged();
	}

	Optional<Move> chooseMove() {
		return chooseMove(chooseEvaluator());
	}

	private Optional<Move> chooseMove(MoveEvaluator evaluator) {
		List<Move> candidates = new ArrayList<>();
		for (int h = 1; h <= 8; h++) {
			for (int v = 1; v <= 8; v++) {
				Figure figure = board.getSquare(h, v).getFigure();
				if (figure != null && figure.isWhiteFigure() == board.isWhiteMove()) {
					List<Move> moves = figure.getAllMoves(MoveFilter.VALID_MOVES, board);
					if (moves != null) {
						candidates.addAll(moves);
					}
				}
			}
		}
		for (Move move : candidates) {
			move.setScore(evaluator.score(move));
		}
		// Collections.max keeps the first candidate when scores tie.
		return candidates.isEmpty() ? Optional.empty()
			: Optional.of(Collections.max(candidates, Comparator.comparingInt(Move::getScore)));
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
