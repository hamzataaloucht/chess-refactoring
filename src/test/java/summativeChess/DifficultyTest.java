package summativeChess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DifficultyTest {

    @Test
    void sliderNumbersMatchTheOldConstants() {
        assertEquals(Difficulty.PASSIVE, Difficulty.fromIndex(0));
        assertEquals(Difficulty.AGGRESSIVE, Difficulty.fromIndex(1));
        assertEquals(Difficulty.EASY, Difficulty.fromIndex(2));
        assertEquals(Difficulty.MEDIUM, Difficulty.fromIndex(3));
    }

    @Test
    void everyDifficultyGoesBackToItsNumber() {
        for (Difficulty difficulty : Difficulty.values()) {
            assertEquals(difficulty, Difficulty.fromIndex(difficulty.getIndex()));
        }
    }

    @Test
    void unknownNumberIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> Difficulty.fromIndex(7));
    }
}
