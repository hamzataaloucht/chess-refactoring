package summativeChess;

public class Queen extends SlidingPiece {

   // Like a rook (up, down, right, left) and a bishop (the four diagonals)
   private static final int[][] DIRECTIONS = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 },
         { 1, 1 }, { -1, 1 }, { 1, -1 }, { -1, -1 } };

   public Queen( boolean whiteFigure ) {
      super( whiteFigure, "Q", 8 );
   }

   @Override
   protected int[][] directions() {
      return DIRECTIONS;
   }
}
