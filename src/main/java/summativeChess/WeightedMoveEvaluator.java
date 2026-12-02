package summativeChess;

import java.util.ArrayList;
import java.util.List;

/**
 * The computer player's way of scoring a move: material, safety, check, position and pressure
 * on the enemy king, each multiplied by a weight that depends on the difficulty.
 * Moved out of AIMove so other ways of scoring can be used instead (Strategy pattern).
 */
public class WeightedMoveEvaluator implements MoveEvaluator {

	private final Board board;
	private final Difficulty difficulty;

	public WeightedMoveEvaluator(Board board, Difficulty difficulty) {
		this.board = board;
		this.difficulty = difficulty;
	}

	/**
	 * Evaluates how good a move is Dependency: Board, ArrayList, Figure, Move,
	 * King Date created: 10 January 2016 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param move the move that will be
	 *         evaluated @return int the score of the move @throws
	 */
	@Override
	public int score(Move move) {
		// Move's score
		int score = 0;
		// If move eats a figure
		if (move.getEatenFigure() != null) {
			// Adds on the eaten figure's cost
			score += move.getEatenFigure().getScore() * getWeight(difficulty.figureCost);
			// If that square is also under attack, subtract the figure's risk
			if (board.isUnderAttack(move.getDestination(), move.getFigure().isWhiteFigure())) {
				score -= move.getFigure().getScore() * getWeight(difficulty.figureRisk);
			}

		} else {
			// If that square only under attack, subtract the figure's cost
			if (board.isUnderAttack(move.getDestination(), move.getFigure().isWhiteFigure())) {
				score -= move.getFigure().getScore() * getWeight(difficulty.figureCost);
			}
		}
		// Adds on the figure's risk if if successfully gets out of danger from
		// being eaten, excluding the King
		if (board.isUnderAttack(move.getStart(), move.getFigure().isWhiteFigure())) {
			if (!board.isUnderAttack(move.getDestination(), move.getFigure().isWhiteFigure())) {
				if (!(move.getFigure() instanceof King)) {
					score += move.getFigure().getScore() * getWeight(difficulty.figureRisk);
				}
			}
		}

		// To discourage king moves
		if (move.getFigure() instanceof King) {
			score -= getWeight(difficulty.kingLaziness);
		}

		// To discourage repeat moves
		if (board.getMoveHistory().size() - 2 > 0) {
			Move previousMove = board.getMoveHistory().get(board.getMoveHistory().size() - 2);
			if (move.getDestination() == previousMove.getStart()) {
				score -= getWeight(difficulty.discourageRepeat);
			}
		}

		// To value positioning
		score += findSquareWorth(move.getDestination()) * getWeight(difficulty.positioning);
		// To value check
		if (move.isCheck()) {
			score += getWeight(difficulty.check);
		}
		// To value checkmate
		if (move.isCheckmate()) {
			score += getWeight(difficulty.checkmate);
		}

		// Adds on a dynamic positioning score
		score += dynamicPositionScore(move);

		move.setScore(score);

		return score;
	}

	/**
	 * Finds the value of a square position, center being worth more than the
	 * outer edges Dependency: Square Date created: 10 November 2015 Last
	 * modified: 20 December 2015
	 * 
	 * @author Dennis Krasnov
	 * @param square
	 *            that is going to get evaluated
	 * @return int the value of that square
	 * @throws none
	 */
	public int findSquareWorth(Square square) {
		// Score for the position
		int score = 0;
		// X axis location
		int h = square.getHPos();
		// Y axis location
		int v = square.getVPos();

		// Horizontal calculation
		if (h == 1 || h == 8) {
			score += 1;
		} else if (h == 2 || h == 7) {
			score += 2;
		} else if (h == 3 || h == 6) {
			score += 3;
		} else if (h == 4 || h == 5) {
			score += 4;
		}

		// Vertical calculation
		if (v == 1 || v == 8) {
			score += 1;
		} else if (v == 2 || v == 7) {
			score += 2;
		} else if (v == 3 || v == 6) {
			score += 3;
		} else if (v == 4 || v == 5) {
			score += 4;
		}

		return score;
	}

	/**
	 * Adds on the weight to the logic, adds a 10% randomness factor to
	 * discourage repeat moves even further Dependency: Math Date created: 10
	 * January 2016 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param weight one weight of the current
	 *         difficulty @return int the weight, changed by up to 10% @throws none
	 */
	private int getWeight(int weight) {
		return (int) (weight * (Math.random() * 0.2 + 0.9));
	}

	/**
	 * Evaluates how good a move is by playing the move, analysing it, then
	 * rolling it back Dependency: Board, ArrayList, Figure, Move Date created:
	 * 10 January 2016 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param move the move that will be
	 *         evaluated @return int the additional score to added to the total
	 *         score of the move @throws none
	 */
	private int dynamicPositionScore(Move move) {
		// Move's score
		int score = 0;
		// List of my figures
		List<Figure> myFigures = new ArrayList<Figure>();
		// Enemy King
		Figure enemyKing = null;
		// Number of attacks around king before move
		int beforeAttacksAroundEnemyKing = 0;
		// Number of attacks around king after move
		int afterAttacksAroundEnemyKing = 0;
		// Total of potential eaten figures's score before move
		int beforeSumOfAttacks = 0;
		// Total of potential eaten figures's score after move
		int afterSumOfAttacks = 0;

		// Finds all of my figures and enemy king
		for (int h = 1; h <= 8; h++) {
			for (int v = 1; v <= 8; v++) {
				Figure figure = board.getSquare(h, v).getFigure();
				if (figure != null && figure.isWhiteFigure() == move.getFigure().isWhiteFigure()) {
					myFigures.add(figure);
				}
				if (figure != null && figure instanceof King
						&& figure.isWhiteFigure() != move.getFigure().isWhiteFigure()) {
					enemyKing = figure;
				}
			}
		}

		// Finds each figure's potential attack worth, adds all to sum
		for (Figure fig : myFigures) {
			List<Move> figureMoves = fig.getAllMoves(MoveFilter.ATTACKABLE_SQUARES, board);
			if (figureMoves != null && !(fig instanceof King)) {
				for (Move m : figureMoves) {
					if (m.getEatenFigure() != null) {
						beforeSumOfAttacks += m.getEatenFigure().getScore();
					}
				}
			}
		}

		// Finds the number of attacks around enemy king, including his allied
		// pieces
		for (Move m : enemyKing.getAllMoves(MoveFilter.ALL_POSSIBILITIES, board)) {
			if (board.isUnderAttack(m.getDestination(), m.getFigure().isWhiteFigure())) {
				beforeAttacksAroundEnemyKing++;
			}
		}

		// Move
		// Clear old figure location
		move.getStart().setFigure(null);
		// Set new figure location
		move.getDestination().setFigure(move.getFigure());

		// Finds each figure's potential attack worth, adds all to sum
		for (Figure fig : myFigures) {
			List<Move> figureMoves = fig.getAllMoves(MoveFilter.ATTACKABLE_SQUARES, board);
			if (figureMoves != null && !(fig instanceof King)) {
				for (Move m : figureMoves) {
					if (m.getEatenFigure() != null) {
						afterSumOfAttacks += m.getEatenFigure().getScore();
					}
				}
			}
		}

		// Finds the number of attacks around enemy king, including his allied
		// pieces
		for (Move m : enemyKing.getAllMoves(MoveFilter.ALL_POSSIBILITIES, board)) {
			if (board.isUnderAttack(m.getDestination(), m.getFigure().isWhiteFigure())) {
				afterAttacksAroundEnemyKing++;
			}
		}

		// Ads the weighted score of the difference in between before and after
		// the move
		score += (afterAttacksAroundEnemyKing - beforeAttacksAroundEnemyKing) * getWeight(difficulty.attackAroundEnemyKing);
		score += (afterSumOfAttacks - beforeSumOfAttacks) * getWeight(difficulty.attackOnEnemyFigures);

		// Roll back
		move.getStart().setFigure(move.getFigure());
		move.getDestination().setFigure(move.getEatenFigure());
		return score;
	}
}
