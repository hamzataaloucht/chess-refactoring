/**
 * Opens a file, starts playing the game then continues the game if games hasn't ended
 * Date created: 10 November 2015
 * Last modified: 11 January 2016
 * @author Dennis Krasnov
 */
package summativeChess;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Replay implements Runnable {

	// If loop should be stopped or not
	public boolean stopLoop = false;
	// File to open
	private final String file;
	private final Board board;
	private final ChessFrame frame;

	public Replay(String file, Board board, ChessFrame frame) {
		this.file = file;
		this.board = board;
		this.frame = frame;
	}

	/**
	 * Reads in a file, plays the game, restores setting, continues game if it
	 * has not ended Dependency: BufferedReader, ChessFrame, Board, Move,
	 * IOException Date created: 10 November 2015 Last modified: 20 December
	 * 2015
	 * 
	 * @author Dennis Krasnov
	 * @param none
	 * @return none
	 * @throws Will
	 *             notify if FileIo has gone wrong
	 */
	@Override
	public void run() {
		try {
			// File input
			BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
			// Restarts board
			frame.setUpBoard();
			String line = reader.readLine();
			// Clears history
			board.clearHistoryArray();

			// White player name
			board.getWhitePlayer().setName(line);

			// Data will be remembered to be set after game has been run

			line = reader.readLine();
			// Black player name
			board.getBlackPlayer().setName(line);
			line = reader.readLine();
			// Is white ai
			boolean whiteAI = Boolean.parseBoolean(line);

			line = reader.readLine();
			// Is black AI
			boolean blackAI = Boolean.parseBoolean(line);

			line = reader.readLine();
			int whiteMinutes = Integer.parseInt(line);

			line = reader.readLine();
			int whiteSeconds = Integer.parseInt(line);

			line = reader.readLine();
			int blackMinutes = Integer.parseInt(line);

			line = reader.readLine();
			int blackSeconds = Integer.parseInt(line);

			line = reader.readLine();
			if (whiteAI) {
				board.getWhitePlayer().setDifficulty(Integer.parseInt(line));
			} else {
				board.getWhitePlayer().setDifficulty(-1);
			}
			line = reader.readLine();
			if (blackAI) {
				board.getBlackPlayer().setDifficulty(Integer.parseInt(line));
			} else {
				board.getBlackPlayer().setDifficulty(-1);
			}
			line = reader.readLine();

			// End of settings

			if (line.equals("---")) {
				line = reader.readLine();
			} else {
				System.out.println("error");
			}
			// Reads an plays out game
			board.setEndOfGame(false);
			while (line != null && !stopLoop && !board.isEndOfGame()) {
				Move move = new Move(line, board);
				board.performMove(move);
				frame.updateBoard();
				try {
					int sleepTime = 7;
					for(int i = 0; i < sleepTime && !board.isEndOfGame(); i++) {
						Thread.sleep(100);
					}
					
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				if(board.isEndOfGame()) {
					return;
				}
				line = reader.readLine();
			}
			reader.close();
			stopLoop = true;
			if (!board.isEndOfGame()) {
				// Post-replay options set
				board.setWhiteAI(whiteAI);
				board.setBlackAI(blackAI);

				board.getWhitePlayer().setMinutes(whiteMinutes);
				board.getWhitePlayer().setSeconds(whiteSeconds);

				board.getBlackPlayer().setMinutes(blackMinutes);
				board.getBlackPlayer().setSeconds(blackSeconds);
				frame.getTimer().start();
				frame.updateBoard();
				
				// If next move is one of a Ai, will start the chain again
				if (board.isWhiteMove()) {
					if (board.isWhiteAI()) {
						board.aiTurn();
					}
				} else {
					if (board.isBlackAI()) {
						board.aiTurn();
					}
				}
			}

		} catch (IOException evt) {
		}
	}

}
