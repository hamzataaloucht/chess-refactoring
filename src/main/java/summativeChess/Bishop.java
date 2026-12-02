package summativeChess;

public class Bishop extends SlidingPiece {

   // Up-right, up-left, down-right, down-left
   private static final int[][] DIRECTIONS = { { 1, 1 }, { -1, 1 }, { 1, -1 }, { -1, -1 } };

   public Bishop( boolean whiteFigure ) {
      super( whiteFigure, "B", 3 );
   }

   @Override
   protected int[][] directions() {
      return DIRECTIONS;
   }
}
