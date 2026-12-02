package summativeChess;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

final class DialogPromotionHandler implements PromotionHandler {
	private final Board board;
	private final PieceIcons pieceIcons;

	DialogPromotionHandler(Board board, PieceIcons pieceIcons) {
		this.board = board;
		this.pieceIcons = pieceIcons;
	}

	@Override
	public void promote(Square destination, boolean white) {
		Player player = white ? board.getWhitePlayer() : board.getBlackPlayer();
		Runnable showDialog = () -> new PromotionDialog(destination, white, player.getName(), pieceIcons);
		if (SwingUtilities.isEventDispatchThread()) {
			showDialog.run();
			return;
		}

		// The move must wait until the promoted piece has been placed.
		try {
			SwingUtilities.invokeAndWait(showDialog);
		} catch (InterruptedException interrupted) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException("Interrupted while waiting for promotion", interrupted);
		} catch (InvocationTargetException failure) {
			throw new IllegalStateException("Could not show the promotion dialog", failure.getCause());
		}
	}
}
