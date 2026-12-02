package summativeChess;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.swing.ImageIcon;

final class PieceIcons {
    private final Settings options;
    private final Map<String, ImageIcon> iconsByPath = new ConcurrentHashMap<>();

    PieceIcons(Settings options) {
        this.options = options;
    }

    ImageIcon iconFor(Figure piece) {
        String theme = options.getTheme().toLowerCase(Locale.ROOT);
        String color = piece.isWhiteFigure() ? "w" : "b";
        String code = piece.getCode().toLowerCase(Locale.ROOT);
        String path = "/summativeChess/img/" + theme + "/" + color + code + ".png";
        return iconsByPath.computeIfAbsent(path, key -> new ImageIcon(PieceIcons.class.getResource(key)));
    }
}
