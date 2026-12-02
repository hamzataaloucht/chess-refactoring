package summativeChess;

/**
 * The difficulty levels of the computer player. Each level gives its own weights to the parts
 * of a move's score. The index is the number used by the difficulty slider and in save files.
 */
public enum Difficulty {

	//                 cost  risk  check  checkmate  position  aroundKing  attacks  kingLazy  repeat
	PASSIVE   (0, 1000, 1000,  750, 1000000, 25,   0, 0,  0,  0),
	AGGRESSIVE(1, 1000,  500, 5000, 1000000, 75,   0, 0,  0,  0),
	EASY      (2, 1000,  750, 1500, 1000000, 50,   0, 0,  0,  0),
	MEDIUM    (3, 1000,  750, 1500, 1000000, 50, 500, 5, 50, 50);

	private final int index;
	/** Value of the figure a move takes, per point of figure score. */
	final int figureCost;
	/** Risk of losing the moving figure, per point of figure score. */
	final int figureRisk;
	/** Bonus for giving check. */
	final int check;
	/** Bonus for giving checkmate. */
	final int checkmate;
	/** Bonus for moving towards the centre, per point of square worth. */
	final int positioning;
	/** Bonus for each extra attacked square around the enemy king. */
	final int attackAroundEnemyKing;
	/** Bonus for each extra point of enemy figures that can be attacked. */
	final int attackOnEnemyFigures;
	/** Penalty for moving the king. */
	final int kingLaziness;
	/** Penalty for moving back to the square of the previous move. */
	final int discourageRepeat;

	Difficulty(int index, int figureCost, int figureRisk, int check, int checkmate, int positioning,
			int attackAroundEnemyKing, int attackOnEnemyFigures, int kingLaziness, int discourageRepeat) {
		this.index = index;
		this.figureCost = figureCost;
		this.figureRisk = figureRisk;
		this.check = check;
		this.checkmate = checkmate;
		this.positioning = positioning;
		this.attackAroundEnemyKing = attackAroundEnemyKing;
		this.attackOnEnemyFigures = attackOnEnemyFigures;
		this.kingLaziness = kingLaziness;
		this.discourageRepeat = discourageRepeat;
	}

	/** The number used by the slider and in save files. */
	public int getIndex() {
		return index;
	}

	/** Finds the difficulty for a slider or save-file number. */
	public static Difficulty fromIndex(int index) {
		for (Difficulty difficulty : values()) {
			if (difficulty.index == index) {
				return difficulty;
			}
		}
		throw new IllegalArgumentException("Unknown difficulty: " + index);
	}
}
