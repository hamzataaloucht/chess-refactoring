package summativeChess;

public final class Settings {
    private volatile boolean showHighlight = true;
    private volatile boolean soundEffects = true;
    private volatile boolean rotateBoard;
    private volatile String theme = "Classic";

    public boolean isShowHighlight() {
        return showHighlight;
    }

    public void setShowHighlight(boolean showHighlight) {
        this.showHighlight = showHighlight;
    }

    public boolean isSoundEffects() {
        return soundEffects;
    }

    public void setSoundEffects(boolean soundEffects) {
        this.soundEffects = soundEffects;
    }

    public boolean isRotateBoard() {
        return rotateBoard;
    }

    public void setRotateBoard(boolean rotateBoard) {
        this.rotateBoard = rotateBoard;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public void reset() {
        showHighlight = true;
        soundEffects = true;
        rotateBoard = false;
        theme = "Classic";
    }
}
