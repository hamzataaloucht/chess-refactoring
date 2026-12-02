package summativeChess;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

public class PromotionDialog extends JDialog implements ActionListener {
   private final Square location;
   private final PieceIcons pieceIcons;
   // One of these pieces replaces the pawn, depending on the button clicked
   private final Figure rook;
   private final Figure bishop;
   private final Figure knight;
   private final Figure queen;

   PromotionDialog( Square location, boolean white, String playerName, PieceIcons pieceIcons ) {
      this.pieceIcons = pieceIcons;
      setTitle( "Promotion for " + playerName + " - Choose a figure" );
      rook = PieceFactory.create( PieceType.ROOK, white );
      bishop = PieceFactory.create( PieceType.BISHOP, white );
      knight = PieceFactory.create( PieceType.KNIGHT, white );
      queen = PieceFactory.create( PieceType.QUEEN, white );

      this.location = location;
      JPanel pane = (JPanel)getContentPane();
      pane.setBorder( BorderFactory.createEmptyBorder( 10, 10, 10, 10 ) );
      pane.setLayout( new GridLayout( 1, 4, 10, 10 ) );

      JButton rookButton = new JButton();
      rookButton.setIcon( pieceIcons.iconFor(rook) );
      rookButton.addActionListener( this );
      rookButton.setFocusPainted( false );
      pane.add( rookButton );

      JButton knightButton = new JButton();
      knightButton.setIcon( pieceIcons.iconFor(knight) );
      knightButton.addActionListener( this );
      knightButton.setFocusPainted( false );
      pane.add( knightButton );
      
      JButton bishopButton = new JButton();
      bishopButton.setIcon( pieceIcons.iconFor(bishop) );
      bishopButton.addActionListener( this );
      bishopButton.setFocusPainted( false );
      pane.add( bishopButton );

      JButton queenButton = new JButton();
      queenButton.setIcon( pieceIcons.iconFor(queen) );
      queenButton.addActionListener( this );
      queenButton.setFocusPainted( false );
      pane.add( queenButton );

      // Has to choose
      setDefaultCloseOperation( JDialog.DO_NOTHING_ON_CLOSE );
      // Set to be always on top
      setAlwaysOnTop( true );// http://goo.gl/h3vnma
      // Makes dialog customizable
      setModal( true );
      // Disable resize
      setResizable( false );
      // Makes the dialog like an application (with swing components, etc.)
      setModalityType( ModalityType.APPLICATION_MODAL );
      // Size of dialog
      setMinimumSize( new Dimension( 300, 100 ) );
      // Centering by default
      setLocationRelativeTo( null );
      pack();
      setVisible( true );
      
   }

   @Override
   public void actionPerformed( ActionEvent e ) {
	   // If figure icon matches the the button selected's icon - insert figure into board
      Icon icon = ( (JButton)e.getSource() ).getIcon();
      if ( icon.equals( pieceIcons.iconFor(rook) ) ) {
         location.setFigure( rook );
      }
      else if(icon.equals( pieceIcons.iconFor(knight) )) {
         location.setFigure( knight );
      }
      else if(icon.equals( pieceIcons.iconFor(bishop) )) {
         location.setFigure( bishop );
      }
      else if(icon.equals( pieceIcons.iconFor(queen) )) {
         location.setFigure( queen );
      }
      // Delete frame when clicked
      dispose();
   }
}
