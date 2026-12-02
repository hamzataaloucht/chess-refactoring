package summativeChess;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

import javax.print.attribute.standard.JobHoldUntil;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

public class SettingsFrame extends JFrame implements ActionListener {

	private final Board board;
	private final ChessFrame frame;
	private final Settings options;

	// Buttons for highlight
	private JToggleButton enableHighlightButton;
	private JToggleButton disableHighlightButton;

	// Buttons for sound effects
	private JToggleButton enableSoundEffectsButton;
	private JToggleButton disableSoundEffectsButton;

	// Buttons for rotate board
	private JToggleButton enableRotateBoardButton;
	private JToggleButton disableRotateBoardButton;

	// Button for reseting options to default
	private JButton resetOptionsButton;

	// Dropdown for themes
	private JComboBox themeDropDown;
	// The available themes to choose from
	private static String[] availableThemes = new String[] { "Classic", "Cats", "Eyes", "Shapy", "Skulls" };

	/**
	 * Updates the buttons based on the options selected, sets rotateboard
	 * buttons as either enabled or disabled dependant on who's playing
	 * Dependency: none Date created: 10 January 2016 Last modified: 11 January
	 * 2016
	 * 
	 * @author Dennis Krasnov @param none @return none @throws
	 */
	public void updateButtons() {
		// Ensures that the frame has been initialized before calling
		if (enableHighlightButton != null) {
			// Sets button selection to options
			enableHighlightButton.setSelected(options.isShowHighlight());
			disableHighlightButton.setSelected(!options.isShowHighlight());
			enableSoundEffectsButton.setSelected(options.isSoundEffects());
			disableSoundEffectsButton.setSelected(!options.isSoundEffects());
			enableRotateBoardButton.setSelected(options.isRotateBoard());
			disableRotateBoardButton.setSelected(!options.isRotateBoard());
			themeDropDown.setSelectedIndex(Arrays.asList(availableThemes).indexOf(options.getTheme()));
			// Enables/disables rotateboard options based on who's playing
			if (board.isWhiteAI() || board.isBlackAI()) {
				options.setRotateBoard(false);
				enableRotateBoardButton.setEnabled(false);
				disableRotateBoardButton.setEnabled(false);
			} else {
				enableRotateBoardButton.setEnabled(true);
				disableRotateBoardButton.setEnabled(true);
			}
		}
	}

	public SettingsFrame(Board board, ChessFrame frame, Settings options) {
		// Setting title
		super("Settings");
		this.board = board;
		this.frame = frame;
		this.options = options;
		JPanel pane = (JPanel) getContentPane();
		pane.setLayout(new BorderLayout());
		// Setting space between elements
		pane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		// Custom icon
		setIconImage(new ImageIcon(getClass().getResource("chessIcon.png")).getImage());

		// Labels, enaable/disable buttons
		JPanel settingsPane = new JPanel();
		settingsPane.setLayout(new GridLayout(5, 3, 10, 10));

		JLabel highlightLabel = new JLabel("Highlight");
		settingsPane.add(highlightLabel);

		enableHighlightButton = new JToggleButton("Enable");
		enableHighlightButton.setSelected(options.isShowHighlight());
		enableHighlightButton.addActionListener(this);
		settingsPane.add(enableHighlightButton);

		disableHighlightButton = new JToggleButton("Disable");
		disableHighlightButton.setSelected(!options.isShowHighlight());
		disableHighlightButton.addActionListener(this);
		settingsPane.add(disableHighlightButton);

		JLabel soundEffectLabel = new JLabel("Sound Effects");
		settingsPane.add(soundEffectLabel);

		enableSoundEffectsButton = new JToggleButton(" Enable ");
		enableSoundEffectsButton.setSelected(options.isSoundEffects());
		enableSoundEffectsButton.addActionListener(this);
		settingsPane.add(enableSoundEffectsButton);

		disableSoundEffectsButton = new JToggleButton(" Disable ");
		disableSoundEffectsButton.setSelected(!options.isSoundEffects());
		disableSoundEffectsButton.addActionListener(this);
		settingsPane.add(disableSoundEffectsButton);

		JLabel rotateBoardLabel = new JLabel("Rotate Board");
		settingsPane.add(rotateBoardLabel);

		enableRotateBoardButton = new JToggleButton("  Enable  ");
		enableRotateBoardButton.setSelected(options.isRotateBoard());
		enableRotateBoardButton.addActionListener(this);
		settingsPane.add(enableRotateBoardButton);

		disableRotateBoardButton = new JToggleButton("  Disable  ");
		disableRotateBoardButton.setSelected(!options.isRotateBoard());
		disableRotateBoardButton.addActionListener(this);
		settingsPane.add(disableRotateBoardButton);

		JLabel themesLabel = new JLabel("Themes");
		settingsPane.add(themesLabel);

		themeDropDown = new JComboBox(availableThemes);
		themeDropDown.setSelectedIndex(Arrays.asList(availableThemes).indexOf(options.getTheme()));
		themeDropDown.addActionListener(this);
		settingsPane.add(themeDropDown);

		settingsPane.add(new JLabel());

		pane.add(settingsPane, BorderLayout.NORTH);

		resetOptionsButton = new JButton("Reset to default");
		resetOptionsButton.addActionListener(this);
		pane.add(resetOptionsButton);

		if (board.isWhiteAI() || board.isBlackAI()) {
			enableRotateBoardButton.setEnabled(false);
			disableRotateBoardButton.setEnabled(false);
		} else {
			enableRotateBoardButton.setEnabled(true);
			disableRotateBoardButton.setEnabled(true);
		}

		// Size of frame
		setMinimumSize(new Dimension(350, 250));
		setPreferredSize(new Dimension(350, 250));
		// Default location to center
		setLocationRelativeTo(null);
		// Disabling resize
		setResizable(false);
		pack();
		setVisible(true);
	}

	/**
	 * If button has been clicked, switch to its option Dependency: ChessFrame
	 * Date created: 10 January 2016 Last modified: 11 January 2016
	 * 
	 * @author Dennis Krasnov @param e actionEvent @return none @throws
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		String action = e.getActionCommand();
		// Finds correct button (each has different spaces; don't know how to do
		// it otherwise)
		if (action.equals("Enable")) {
			options.setShowHighlight(true);
		} else if (action.equals("Disable")) {
			options.setShowHighlight(false);
		} else if (action.equals(" Enable ")) {
			options.setSoundEffects(true);
		} else if (action.equals(" Disable ")) {
			options.setSoundEffects(false);
		} else if (action.equals("  Enable  ")) {
			if (!options.isRotateBoard() && !board.isWhiteMove()) {
				frame.rotateBoard();
			}
			options.setRotateBoard(true);
		} else if (action.equals("  Disable  ")) {
			if (options.isRotateBoard() && !board.isWhiteMove()) {
				frame.rotateBoard();
			}
			options.setRotateBoard(false);
		} else if (action.equals("Reset to default")) {
			// Reseting options
			options.reset();
		} else {
			// Theme dropdown
			options.setTheme(themeDropDown.getItemAt(themeDropDown.getSelectedIndex()).toString());
			Figure.themeChanged = true;
		}
		updateButtons();
		frame.updateBoard();
	}

}
