package summativeChess;

import java.util.ArrayList;
import java.util.List;

public class Bishop extends Figure {

   public Bishop( boolean whiteFigure ) {
      super( whiteFigure, "B", false, 3 );
   }

   @Override
   protected List<Move> getAllPossibilities(Board board) {

      Square currentSquare = board.whereAmI( this );

      List<Move> possibilities = new ArrayList<Move>();

      addLineToList( possibilities, currentSquare, 1, 1, board ); // Up-Right
      addLineToList( possibilities, currentSquare, -1, 1, board ); // Up-Left
      addLineToList( possibilities, currentSquare, 1, -1, board ); // Down-Right
      addLineToList( possibilities, currentSquare, -1, -1, board ); // Down-Left

      return possibilities;
   }

}
