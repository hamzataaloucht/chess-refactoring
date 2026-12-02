package summativeChess;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

public class Queen extends Figure {

   public Queen( boolean whiteFigure ) {
      super( whiteFigure, "Q", false, 8 );
   }
   
   @Override
   protected List<Move> getAllPossibilities(Board board) {

      Square currentSquare = board.whereAmI( this );

      List<Move> possibilities = new ArrayList<Move>();

      addLineToList( possibilities, currentSquare, 0, 1, board ); // Up
      addLineToList( possibilities, currentSquare, 0, -1, board ); // Down
      addLineToList( possibilities, currentSquare, 1, 0, board ); // Right
      addLineToList( possibilities, currentSquare, -1, 0, board ); // Left

      addLineToList( possibilities, currentSquare, 1, 1, board ); // Up-Right
      addLineToList( possibilities, currentSquare, -1, 1, board ); // Up-Left
      addLineToList( possibilities, currentSquare, 1, -1, board ); // Down-Right
      addLineToList( possibilities, currentSquare, -1, -1, board ); // Down-Left
      return possibilities;
   }
}
