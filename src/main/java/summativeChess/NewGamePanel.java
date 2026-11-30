package summativeChess;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.Hashtable;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;

final class NewGamePanel extends JPanel {
	private final JTextField whiteNameField;
	private final JTextField blackNameField;
	private final JCheckBox whiteAiCheck;
	private final JCheckBox blackAiCheck;
	private final JSlider whiteDifficultySlider;
	private final JSlider blackDifficultySlider;
	private final JSpinner timerSpinner;

	NewGamePanel(ActionListener gameActions) {
		super(new BorderLayout());

		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new GridLayout(1, 2, 5, 0));

		JButton startButton = new JButton("Start");
		startButton.addActionListener(gameActions);
		buttonPane.add(startButton);

		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener(gameActions);
		cancelButton.setBackground(Color.LIGHT_GRAY);
		buttonPane.add(cancelButton);

		JLabel whiteNameLabel = new JLabel("White Player");

		whiteNameField = new JTextField("White pl.");
		whiteNameField.addActionListener(gameActions);

		JLabel blackNameLabel = new JLabel("Black Player");

		blackNameField = new JTextField("Black CPU");
		blackNameField.setEnabled(false);
		blackNameField.addActionListener(gameActions);

		JLabel whiteDifficultyLabel = new JLabel("Difficulty");

		Hashtable<Integer, JLabel> labelTable = new Hashtable<>();
		labelTable.put(0, new JLabel("Passive"));
		labelTable.put(1, new JLabel("Aggressive"));
		labelTable.put(2, new JLabel("Easy"));
		labelTable.put(3, new JLabel("Medium"));

		whiteDifficultySlider = new JSlider(JSlider.VERTICAL, 0, 3, 1);
		whiteDifficultySlider.setPreferredSize(new Dimension(20, 80));
		whiteDifficultySlider.setMajorTickSpacing(1);
		whiteDifficultySlider.setSnapToTicks(true);
		whiteDifficultySlider.setPaintTicks(true);
		whiteDifficultySlider.setPaintLabels(true);
		whiteDifficultySlider.setLabelTable(labelTable);
		whiteDifficultySlider.setEnabled(false);

		JLabel blackDifficultyLabel = new JLabel("Difficulty");

		blackDifficultySlider = new JSlider(JSlider.VERTICAL, 0, 3, 1);
		blackDifficultySlider.setPreferredSize(new Dimension(20, 80));
		blackDifficultySlider.setMajorTickSpacing(1);
		blackDifficultySlider.setSnapToTicks(true);
		blackDifficultySlider.setPaintTicks(true);
		blackDifficultySlider.setPaintLabels(true);
		blackDifficultySlider.setLabelTable(labelTable);

		JPanel timerSpinnerPane = new JPanel();
		timerSpinnerPane.setLayout(new GridLayout(2, 2));

		JLabel timerLabel = new JLabel("Timer");
		timerSpinnerPane.add(timerLabel);

		SpinnerModel timerSpinnerModel = new SpinnerNumberModel(0, 0, 60, 1);
		timerSpinner = new JSpinner(timerSpinnerModel);

		timerSpinnerPane.add(timerSpinner);

		JLabel emptyTimerLabel = new JLabel("");
		timerSpinnerPane.add(emptyTimerLabel);

		JLabel timerDisableLabel = new JLabel("(0 to disable)");
		timerDisableLabel.setHorizontalAlignment(JLabel.HORIZONTAL);
		timerSpinnerPane.add(timerDisableLabel);

		JLabel whiteAiCheckLabel = new JLabel("White CPU");

		whiteAiCheck = new JCheckBox(" ");
		whiteAiCheck.setFocusPainted(false);
		whiteAiCheck.addActionListener(event -> updatePlayerInput(whiteAiCheck,
				whiteNameField, whiteDifficultySlider, "White"));

		JLabel blackAiCheckLabel = new JLabel("Black CPU");

		blackAiCheck = new JCheckBox("  ");
		blackAiCheck.setFocusPainted(false);
		blackAiCheck.setSelected(true);
		blackAiCheck.addActionListener(event -> updatePlayerInput(blackAiCheck,
				blackNameField, blackDifficultySlider, "Black"));

		// Putting the elements together for new game side panel
		// Rigid areas are for spaces in between some elements

		JPanel toTopPane = new JPanel();
		toTopPane.setLayout(new BoxLayout(toTopPane, BoxLayout.PAGE_AXIS));

		toTopPane.add(Box.createRigidArea(new Dimension(0, 50)));
		toTopPane.add(new JSeparator());
		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		JPanel whitePlayerBase = new JPanel();
		whitePlayerBase.setLayout(new GridLayout(2, 2, 0, 5));

		whitePlayerBase.add(whiteNameLabel);
		whitePlayerBase.add(whiteNameField);

		whitePlayerBase.add(whiteAiCheckLabel);
		whitePlayerBase.add(whiteAiCheck);

		toTopPane.add(whitePlayerBase);

		JPanel whitePlayerDifficultyPane = new JPanel();
		whitePlayerDifficultyPane.setLayout(new GridLayout(1, 2));

		whitePlayerDifficultyPane.add(whiteDifficultyLabel);
		whitePlayerDifficultyPane.add(whiteDifficultySlider);

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		toTopPane.add(whitePlayerDifficultyPane);

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		toTopPane.add(new JSeparator());

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		JPanel blackPlayerBase = new JPanel();
		blackPlayerBase.setLayout(new GridLayout(2, 2, 0, 5));

		blackPlayerBase.add(blackNameLabel);
		blackPlayerBase.add(blackNameField);

		blackPlayerBase.add(blackAiCheckLabel);
		blackPlayerBase.add(blackAiCheck);

		toTopPane.add(blackPlayerBase);

		JPanel blackPlayerDifficultyPane = new JPanel();
		blackPlayerDifficultyPane.setLayout(new GridLayout(1, 2));

		blackPlayerDifficultyPane.add(blackDifficultyLabel);
		blackPlayerDifficultyPane.add(blackDifficultySlider);

		toTopPane.add(blackPlayerDifficultyPane);

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		toTopPane.add(new JSeparator());

		toTopPane.add(Box.createRigidArea(new Dimension(0, 10)));

		toTopPane.add(timerSpinnerPane);

		add(toTopPane, BorderLayout.NORTH);
		add(buttonPane, BorderLayout.SOUTH);
	}

	private void updatePlayerInput(JCheckBox cpuCheck, JTextField nameField,
			JSlider difficultySlider, String color) {
		boolean cpu = cpuCheck.isSelected();
		nameField.setText(color + (cpu ? " CPU" : " pl."));
		nameField.setEnabled(!cpu);
		difficultySlider.setEnabled(cpu);
	}

	String getWhiteName() {
		return whiteNameField.getText().trim();
	}

	String getBlackName() {
		return blackNameField.getText().trim();
	}

	boolean isWhiteCpu() {
		return whiteAiCheck.isSelected();
	}

	boolean isBlackCpu() {
		return blackAiCheck.isSelected();
	}

	int getWhiteDifficulty() {
		return whiteDifficultySlider.getValue();
	}

	int getBlackDifficulty() {
		return blackDifficultySlider.getValue();
	}

	int getTimerMinutes() {
		return (int) timerSpinner.getValue();
	}
}
