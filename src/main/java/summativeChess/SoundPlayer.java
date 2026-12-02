package summativeChess;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

final class SoundPlayer implements GameListener {
	private final Settings options;
	private final Clip biteSound = openClip("bite");
	private final Clip checkmateSound = openClip("tadaa");
	private final Clip moveSound = openClip("move");
	private final Clip checkSound = openClip("alarm");
	private final Clip stalemateSound = openClip("trombone");
	private final Clip castlingSound = openClip("castle");

	SoundPlayer(Settings options) {
		this.options = options;
	}

	@Override
	public void onMovePerformed(Move move) {
		if (!options.isSoundEffects()) {
			return;
		}
		if (move.isCheckmate()) {
			playCheckmateSound();
		} else if (move.isCheck()) {
			playCheckSound();
		} else if (move.isStalemate()) {
			playStalemateSound();
		} else {
			switch (move.getTypeOfTurn()) {
				case CASTLE_LEFT, CASTLE_RIGHT -> playCastleSound();
				case MOVE -> playMoveSound();
				case ATTACK -> playBiteSound();
				case ALLIED_ATTACK -> { }
			}
		}
	}

	void playBiteSound() {
		play(biteSound, "bite");
	}

	void playCheckmateSound() {
		play(checkmateSound, "tadaa");
	}

	void playMoveSound() {
		play(moveSound, "move");
	}

	void playCheckSound() {
		play(checkSound, "alarm");
	}

	void playStalemateSound() {
		play(stalemateSound, "trombone");
	}

	void playCastleSound() {
		play(castlingSound, "castle");
	}

	private Clip openClip(String name) {
		URL resource = SoundPlayer.class.getResource(name + ".wav");
		if (resource == null) {
			reportFailure(name, "resource not found");
			return null;
		}

		Clip clip = null;
		try (AudioInputStream stream = AudioSystem.getAudioInputStream(resource)) {
			clip = AudioSystem.getClip();
			clip.open(stream);
			return clip;
		} catch (IOException | LineUnavailableException | UnsupportedAudioFileException | RuntimeException failure) {
			if (clip != null) {
				clip.close();
			}
			reportFailure(name, failure.toString());
			return null;
		}
	}

	private void play(Clip clip, String name) {
		if (clip == null) {
			return;
		}
		try {
			clip.setFramePosition(0);
			clip.start();
		} catch (RuntimeException failure) {
			reportFailure(name, failure.toString());
		}
	}

	private void reportFailure(String name, String reason) {
		System.err.println("Cannot play chess sound " + name + ".wav: " + reason);
	}
}
