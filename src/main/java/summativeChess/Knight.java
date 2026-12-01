package summativeChess;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Figure {

   public Knight( boolean whiteFigure ) {
      super( whiteFigure, "N", false, 2 );
   }
   
   @Override
   protected List<Move> getAllPossibilities(Board board) {

      Square currentSquare = board.whereAmI( this );
      int turn = board.getTurn();

      List<Move> possibilities = new ArrayList<Move>();

      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, 1, 2 ), turn ); // Up-Up-Right
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, -1, 2 ), turn ); // Up-Up-Left
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, 2, 1 ), turn ); // Up-Right-Right
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, -2, 1 ), turn ); // Up-Left-Left
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, 1, -2 ), turn ); // Down-Down-Right
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, -1, -2 ), turn ); // Down-Down-Left
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, 2, -1 ), turn ); // Down-Right-Right
      addIfOnBoard( possibilities, currentSquare, board.getNextSquare( currentSquare, -2, -1 ), turn ); // Down-Left-Left
      return possibilities;
   }

}
